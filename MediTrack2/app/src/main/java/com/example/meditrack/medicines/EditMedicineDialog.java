package com.example.meditrack.medicines;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.meditrack.R;

public class EditMedicineDialog extends Dialog {

    private MedicineModel medicine;
    private Runnable onUpdate;
    private MedicineDbHelper db;

    private EditText etName, etBatch, etExpiry, etQty, etPrice;
    private Button btnUpdate, btnCancel;

    // ✅ REQUIRED CONSTRUCTOR (matches adapter)
    public EditMedicineDialog(Context context,
                              MedicineModel medicine,
                              Runnable onUpdate) {
        super(context);
        this.medicine = medicine;
        this.onUpdate = onUpdate;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_edit_medicine);
        setCancelable(true);

        if (getWindow() != null) {
            getWindow().setLayout(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.MATCH_PARENT
            );
        }


        db = new MedicineDbHelper(getContext());

        // 🔹 Bind views
        etName = findViewById(R.id.etName);
        etBatch = findViewById(R.id.etBatch);
        etExpiry = findViewById(R.id.etExpiry);
        etQty = findViewById(R.id.etQty);
        etPrice = findViewById(R.id.etPrice);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnCancel = findViewById(R.id.btnCancel);

        // 🔹 Pre-fill existing data
        etName.setText(medicine.name);
        etBatch.setText(medicine.batch);
        etExpiry.setText(medicine.expiry);
        etQty.setText(String.valueOf(medicine.quantity));
        etPrice.setText(String.valueOf(medicine.price));

        // 🔹 Update button
        btnUpdate.setOnClickListener(v -> updateMedicine());

        // 🔹 Cancel button
        btnCancel.setOnClickListener(v -> dismiss());
    }

    // ================= UPDATE MEDICINE =================
    private void updateMedicine() {

        String name = etName.getText().toString().trim();
        String batch = etBatch.getText().toString().trim();
        String expiry = etExpiry.getText().toString().trim();
        String qtyStr = etQty.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();

        if (TextUtils.isEmpty(name) ||
                TextUtils.isEmpty(batch) ||
                TextUtils.isEmpty(expiry) ||
                TextUtils.isEmpty(qtyStr) ||
                TextUtils.isEmpty(priceStr)) {

            Toast.makeText(getContext(),
                    "All fields are required",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int qty = Integer.parseInt(qtyStr);
        double price = Double.parseDouble(priceStr);

        // 🔹 Update DB
        db.updateMedicine(
                medicine.id,
                name,
                batch,
                expiry,
                qty,
                price
        );

        // 🔹 Update local object
        medicine.name = name;
        medicine.batch = batch;
        medicine.expiry = expiry;
        medicine.quantity = qty;
        medicine.price = price;

        // 🔹 Notify adapter
        if (onUpdate != null) onUpdate.run();

        Toast.makeText(getContext(),
                "Medicine updated",
                Toast.LENGTH_SHORT).show();

        dismiss();
    }
}
