package com.example.meditrack.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.meditrack.R;
import com.example.meditrack.medicines.MedicineAdapter;
import com.example.meditrack.medicines.MedicineDbHelper;
import com.example.meditrack.medicines.MedicineModel;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class report extends Fragment {

    TextView tvTotalMedicines, tvTotalStock, tvTotalValue, tvLoss;
    EditText etSearchReport;
    RecyclerView rvReport;
    Button btnExportReport;

    MedicineAdapter adapter;
    List<MedicineModel> list;

    MedicineDbHelper db;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_report, container, false);

        // Initialize views
        tvTotalMedicines = v.findViewById(R.id.tvTotalMedicines);
        tvTotalStock = v.findViewById(R.id.tvTotalStock);
        tvTotalValue = v.findViewById(R.id.tvTotalValue);
        tvLoss = v.findViewById(R.id.tvLoss);
        etSearchReport = v.findViewById(R.id.etSearchReport);
        rvReport = v.findViewById(R.id.rvReport);
        btnExportReport = v.findViewById(R.id.btnExportReport);

        db = new MedicineDbHelper(getContext());
        list = db.getAllMedicines();

        // Setup RecyclerView
        rvReport.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new MedicineAdapter(getContext(), list);
        rvReport.setAdapter(adapter);

        updateSummary();

        // Search / Filter
        etSearchReport.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMedicines(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Export / Share
        btnExportReport.setOnClickListener(v1 -> exportReport());

        return v;
    }

    // Update summary cards
    private void updateSummary() {
        int totalMedicines = list.size();
        int totalStock = 0;
        double totalValue = 0;
        int totalLoss = 0;

        String today = new SimpleDateFormat("dd/MM/yyyy").format(new Date());

        for (MedicineModel m : list) {
            totalStock += m.quantity;
            totalValue += m.quantity * m.price;

            // Calculate today's additions for Loss (or Growth)
            if (m.dateAdded != null && m.dateAdded.equals(today)) {
                totalLoss += m.quantity;
            }
        }

        DecimalFormat df = new DecimalFormat("#.##");

        tvTotalMedicines.setText("Medicines\n" + totalMedicines);
        tvTotalStock.setText("Stock\n" + totalStock);
        tvTotalValue.setText("Value\n₹" + df.format(totalValue));
        tvLoss.setText("Loss\n₹" + df.format(totalLoss));
    }

    // Filter RecyclerView list
    private void filterMedicines(String query) {
        List<MedicineModel> filtered = new ArrayList<>();
        for (MedicineModel m : list) {
            if (m.name.toLowerCase().contains(query.toLowerCase()) ||
                    m.batch.toLowerCase().contains(query.toLowerCase())) {
                filtered.add(m);
            }
        }
        adapter.updateList(filtered);
    }

    // Export / Share report
    private void exportReport() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("Medicine Report\n\n");
            sb.append(tvTotalMedicines.getText()).append("\n");
            sb.append(tvTotalStock.getText()).append("\n");
            sb.append(tvTotalValue.getText()).append("\n");
            sb.append(tvLoss.getText()).append("\n\n");
            sb.append("Details:\n");

            for (MedicineModel m : list) {
                sb.append(m.name).append(" | ")
                        .append(m.batch).append(" | ")
                        .append(m.expiry).append(" | ")
                        .append(m.quantity).append(" units | ₹")
                        .append(m.price).append("\n");
            }

            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, sb.toString());
            startActivity(Intent.createChooser(intent, "Share Report via"));
        } catch (Exception e) {
            Toast.makeText(getContext(), "Error exporting report", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }
}
