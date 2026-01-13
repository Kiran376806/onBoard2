package com.example.meditrack.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.meditrack.R;
import com.example.meditrack.alert.AlertAdapter;
import com.example.meditrack.medicines.MedicineModel;
import com.google.android.material.tabs.TabLayout;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class alert extends Fragment {

    private TabLayout tabLayout;
    private RecyclerView rvAlerts;
    private EditText etSearch;

    private AlertAdapter adapter;
    private List<MedicineModel> allMedicines = new ArrayList<>();
    private List<MedicineModel> filteredList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_alert, container, false);

        // ===== INIT VIEWS =====
        tabLayout = view.findViewById(R.id.tabLayout);
        rvAlerts = view.findViewById(R.id.rvAlerts);
        etSearch = view.findViewById(R.id.etSearchAlert);

        // ===== SETUP RECYCLERVIEW =====
        rvAlerts.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new AlertAdapter(getContext(), new ArrayList<>());
        rvAlerts.setAdapter(adapter);

        // ===== LOAD DATA =====
        loadAllMedicines();

        // ===== DEFAULT TAB =====
        loadExpiringMedicines();

        // ===== TAB SWITCH =====
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                switch (tab.getPosition()) {
                    case 0: loadExpiringMedicines(); break;
                    case 1: loadLowStockMedicines(); break;
                    case 2: loadExpiredMedicines(); break;
                }
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        // ===== SEARCH FILTER =====
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMedicines(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    // ===== LOAD MEDICINES =====
    private void loadAllMedicines() {
        allMedicines.add(new MedicineModel("Paracetamol 500mg", "BT2501", "15/10/2025", 120));
        allMedicines.add(new MedicineModel("Amoxicillin 250mg", "BT2502", "20/10/2025", 85));
        allMedicines.add(new MedicineModel("Ibuprofen 400mg", "BT2503", "05/10/2025", 10));
        allMedicines.add(new MedicineModel("Cough Syrup", "BT2504", "25/12/2025", 5));
    }

    private void filterMedicines(String query) {
        filteredList.clear();
        for (MedicineModel m : allMedicines) {
            if (m.name.toLowerCase().contains(query.toLowerCase()) ||
                    m.batch.toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(m);
            }
        }
        adapter.updateList(filteredList);
    }

    private void loadExpiringMedicines() {
        filteredList.clear();
        for (MedicineModel m : allMedicines) {
            int daysLeft = calculateDaysLeft(m.expiry);
            if (daysLeft > 0 && daysLeft <= 30) filteredList.add(m);
        }
        adapter.updateList(filteredList);
    }

    private void loadLowStockMedicines() {
        filteredList.clear();
        for (MedicineModel m : allMedicines) {
            if (m.quantity <= 20) filteredList.add(m);
        }
        adapter.updateList(filteredList);
    }

    private void loadExpiredMedicines() {
        filteredList.clear();
        for (MedicineModel m : allMedicines) {
            if (calculateDaysLeft(m.expiry) < 0) filteredList.add(m);
        }
        adapter.updateList(filteredList);
    }

    private int calculateDaysLeft(String expiryDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        try {
            Date exp = sdf.parse(expiryDate);
            Date today = new Date();
            return (int)((exp.getTime() - today.getTime()) / (1000 * 60 * 60 * 24));
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
