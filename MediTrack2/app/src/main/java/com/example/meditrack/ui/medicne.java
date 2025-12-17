package com.example.meditrack.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.meditrack.R;
import com.example.meditrack.medicines.AddMedicineDialog;
import com.example.meditrack.medicines.MedicineAdapter;
import com.example.meditrack.medicines.MedicineDbHelper;
import com.example.meditrack.medicines.MedicineModel;

import java.util.List;

public class medicne extends Fragment {

    RecyclerView recycler;
    EditText etSearch;
    MedicineAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b) {
        View v = i.inflate(R.layout.fragment_medicne, c, false);

        recycler = v.findViewById(R.id.recyclerMedicines);
        etSearch = v.findViewById(R.id.etSearch);

        recycler.setLayoutManager(new LinearLayoutManager(getContext()));

        List<MedicineModel> list =
                new MedicineDbHelper(getContext()).getAllMedicines();

        adapter = new MedicineAdapter(getContext(), list);
        recycler.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            public void onTextChanged(CharSequence s, int a, int b, int c) {
                adapter.filter(s.toString());
            }
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) {}
        });

        v.findViewById(R.id.btnAddMedicine).setOnClickListener(v1 ->
                new AddMedicineDialog(getContext(), () -> {
                    // Refresh the adapter after adding medicine
                    List<MedicineModel> updatedList =
                            new MedicineDbHelper(getContext()).getAllMedicines();
                    adapter.updateList(updatedList); // Make sure your adapter has updateList() method
                }).show()
        );

        return v;
    }
}
