package com.example.meditrack.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.meditrack.R;
import com.example.meditrack.alert.AlertAdapter;
import com.example.meditrack.medicines.MedicineDbHelper;
import com.example.meditrack.medicines.MedicineModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class alert extends Fragment {

    RecyclerView rvExpired, rvExpiring, rvLowStock;
    AlertAdapter expiredAdapter, expiringAdapter, lowStockAdapter;
    MedicineDbHelper db;

    List<MedicineModel> expiredList, expiringList, lowStockList;
    List<MedicineModel> expiredFull, expiringFull, lowStockFull;

    TextView tvExpiredCount, tvExpiringCount, tvLowStockCount;
    EditText etSearch;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_alert, container, false);

        etSearch = v.findViewById(R.id.etSearchAlert);

        rvExpired = v.findViewById(R.id.rvExpired);
        rvExpiring = v.findViewById(R.id.rvExpiring);
        rvLowStock = v.findViewById(R.id.rvLowStock);

        tvExpiredCount = v.findViewById(R.id.tvExpiredCount);
        tvExpiringCount = v.findViewById(R.id.tvExpiringCount);
        tvLowStockCount = v.findViewById(R.id.tvLowStockCount);

        db = new MedicineDbHelper(getContext());
        List<MedicineModel> allMedicines = db.getAllMedicines();

        expiredList = new ArrayList<>();
        expiringList = new ArrayList<>();
        lowStockList = new ArrayList<>();
        expiredFull = new ArrayList<>();
        expiringFull = new ArrayList<>();
        lowStockFull = new ArrayList<>();

        classifyMedicines(allMedicines);

        expiredAdapter = new AlertAdapter(getContext(), expiredList);
        expiringAdapter = new AlertAdapter(getContext(), expiringList);
        lowStockAdapter = new AlertAdapter(getContext(), lowStockList);

        rvExpired.setLayoutManager(new LinearLayoutManager(getContext()));
        rvExpired.setAdapter(expiredAdapter);
        rvExpiring.setLayoutManager(new LinearLayoutManager(getContext()));
        rvExpiring.setAdapter(expiringAdapter);
        rvLowStock.setLayoutManager(new LinearLayoutManager(getContext()));
        rvLowStock.setAdapter(lowStockAdapter);

        updateCounts();

        etSearch.addTextChangedListener(new TextWatcher() {
            public void onTextChanged(CharSequence s, int a, int b, int c) { filterList(s.toString()); }
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) {}
        });

        return v;
    }

    private void classifyMedicines(List<MedicineModel> allMedicines) {
        expiredList.clear(); expiringList.clear(); lowStockList.clear();
        expiredFull.clear(); expiringFull.clear(); lowStockFull.clear();

        for (MedicineModel m : allMedicines) {
            try {
                // Match your stored format (dd-MM-yyyy)
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                sdf.setLenient(false);
                Date expDate = sdf.parse(m.expiry);
                long diffDays = (expDate.getTime() - System.currentTimeMillis()) / (24*60*60*1000);

                if (diffDays < 0) { expiredList.add(m); expiredFull.add(m); }
                else if (diffDays <= 30) { expiringList.add(m); expiringFull.add(m); }

                if (m.quantity <= 5) { lowStockList.add(m); lowStockFull.add(m); }

            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    private void updateCounts() {
        tvExpiredCount.setText("Expired: " + expiredList.size());
        tvExpiringCount.setText("Expiring Soon: " + expiringList.size());
        tvLowStockCount.setText("Low Stock: " + lowStockList.size());
    }

    private void filterList(String text) {
        expiredList.clear(); expiringList.clear(); lowStockList.clear();

        for (MedicineModel m : expiredFull) { if (m.name.toLowerCase().contains(text.toLowerCase())) expiredList.add(m); }
        for (MedicineModel m : expiringFull) { if (m.name.toLowerCase().contains(text.toLowerCase())) expiringList.add(m); }
        for (MedicineModel m : lowStockFull) { if (m.name.toLowerCase().contains(text.toLowerCase())) lowStockList.add(m); }

        expiredAdapter.notifyDataSetChanged();
        expiringAdapter.notifyDataSetChanged();
        lowStockAdapter.notifyDataSetChanged();

        updateCounts();
    }
}
