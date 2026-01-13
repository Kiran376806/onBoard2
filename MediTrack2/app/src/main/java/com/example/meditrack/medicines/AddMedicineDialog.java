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

public class AddMedicineDialog extends Dialog {

    private MedicineDbHelper db;
    private Runnable onAdded;

    private EditText etName, etBatch, etExpiry, etQty, etPrice;
    private Button btnSave, btnCancel;

    // ✅ Constructor
    public AddMedicineDialog(Context context, Runnable onAdded) {
        super(context);
        this.onAdded = onAdded;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Remove title bar
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_add_medicine);
        setCancelable(true);

        // Make dialog full screen
        if (getWindow() != null) {
            getWindow().setLayout(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.MATCH_PARENT
            );
        }

        db = new MedicineDbHelper(getContext());

        // Bind views
        etName = findViewById(R.id.etName);
        etBatch = findViewById(R.id.etBatch);
        etExpiry = findViewById(R.id.etExpiry);
        etQty = findViewById(R.id.etQty);
        etPrice = findViewById(R.id.etPrice);

        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        btnSave.setOnClickListener(v -> addMedicine());
        btnCancel.setOnClickListener(v -> dismiss());
    }

    // ================= ADD MEDICINE =================
    private void addMedicine() {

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

        db.insertMedicine(name, batch, expiry, qty, price);

        Toast.makeText(getContext(),
                "Medicine added",
                Toast.LENGTH_SHORT).show();

        if (onAdded != null) onAdded.run();

        dismiss();
    }
}
