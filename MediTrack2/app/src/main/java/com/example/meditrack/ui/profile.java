package com.example.meditrack.ui;

import android.app.Dialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;

import com.example.meditrack.R;
import com.example.meditrack.database.DBHelper;
import com.example.meditrack.login_signup;
import com.example.meditrack.session.SessionManager;

public class profile extends Fragment {

    TextView tvName, tvEmail, tvPhone, tvPharmacy;
    CardView cvAbout, cvHelp;
    Button btnEditProfile, btnLogout;
    Switch switchDark;
    DBHelper db;
    SessionManager session;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // ===== INIT VIEWS =====
        tvName = view.findViewById(R.id.tvName);
        tvEmail = view.findViewById(R.id.tvEmail);
        tvPhone = view.findViewById(R.id.tvPhone);
        tvPharmacy = view.findViewById(R.id.tvPharmacy);

        cvAbout = view.findViewById(R.id.tvAbout);
        cvHelp = view.findViewById(R.id.tvHelp);

        btnEditProfile = view.findViewById(R.id.btnEditProfile);
        btnLogout = view.findViewById(R.id.btnLogout);
        switchDark = view.findViewById(R.id.switchDark);

        db = new DBHelper(requireContext());
        session = new SessionManager(requireContext());

        // ===== LOAD USER DATA =====
        loadUser();

        // ===== SETUP DARK MODE =====
        setupDarkMode();

        // ===== CLICK LISTENERS =====
        btnEditProfile.setOnClickListener(v -> showEditProfileDialog());

        btnLogout.setOnClickListener(v -> {
            session.logout(); // clear session
            startActivity(new Intent(getActivity(), login_signup.class));
            getActivity().finish();
        });

        cvAbout.setOnClickListener(v -> showInfoDialog(
                "About",
                "MediTrack App v1.0\n\nThis app helps you track medicines and manage your pharmacy profile easily."
        ));

        cvHelp.setOnClickListener(v -> showInfoDialog(
                "Help & Support",
                "For support, contact us at support@meditrack.com or call +91 9876543210."
        ));

        return view;
    }

    // ===== LOAD USER FROM SQLITE =====
    private void loadUser() {
        Cursor c = db.getUser();
        if (c != null && c.moveToFirst()) {
            int nameIndex = c.getColumnIndex("name");
            int emailIndex = c.getColumnIndex("email");
            int phoneIndex = c.getColumnIndex("phone");
            int pharmacyIndex = c.getColumnIndex("pharmacy");

            if (nameIndex >= 0) tvName.setText(c.getString(nameIndex));
            if (emailIndex >= 0) tvEmail.setText(c.getString(emailIndex));
            if (phoneIndex >= 0) tvPhone.setText(c.getString(phoneIndex));
            if (pharmacyIndex >= 0) tvPharmacy.setText(c.getString(pharmacyIndex));
        }
        if (c != null) c.close();
    }

    // ===== DARK MODE =====
    private void setupDarkMode() {
        switchDark.setChecked(session.isDarkMode());
        switchDark.setOnCheckedChangeListener((buttonView, isChecked) -> {
            session.setDarkMode(isChecked);
            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES
                            : AppCompatDelegate.MODE_NIGHT_NO
            );
        });
    }

    // ===== EDIT PROFILE DIALOG =====
    private void showEditProfileDialog() {
        final Dialog dialog = new Dialog(requireContext());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_edit_profile);
        dialog.setCancelable(true);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(R.drawable.dialog_bg);

            DisplayMetrics metrics = getResources().getDisplayMetrics();
            int width = metrics.widthPixels;
            int height = metrics.heightPixels;
            dialog.getWindow().setLayout((int)(width * 0.9), (int)(height * 0.7)); // large dialog
        }

        EditText etName = dialog.findViewById(R.id.etName);
        EditText etPhone = dialog.findViewById(R.id.etPhone);
        EditText etPharmacy = dialog.findViewById(R.id.etPharmacy);
        Button btnSave = dialog.findViewById(R.id.btnSave);

        etName.setText(tvName.getText().toString());
        etPhone.setText(tvPhone.getText().toString());
        etPharmacy.setText(tvPharmacy.getText().toString());

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String pharmacy = etPharmacy.getText().toString().trim();
            if (!name.isEmpty() && !phone.isEmpty() && !pharmacy.isEmpty()) {
                loadUser(); // refresh data
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    // ===== ABOUT / HELP INFO DIALOG =====
    private void showInfoDialog(String title, String message) {
        final Dialog dialog = new Dialog(requireContext());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_info);
        dialog.setCancelable(true);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(R.drawable.dialog_bg);

            DisplayMetrics metrics = getResources().getDisplayMetrics();
            int width = metrics.widthPixels;
            int height = metrics.heightPixels;
            dialog.getWindow().setLayout((int)(width * 0.9), (int)(height * 0.6));
        }

        TextView tvTitle = dialog.findViewById(R.id.tvTitle);
        TextView tvMessage = dialog.findViewById(R.id.tvMessage);
        Button btnClose = dialog.findViewById(R.id.btnClose);

        tvTitle.setText(title);
        tvMessage.setText(message);

        btnClose.setOnClickListener(v -> dialog.dismiss());

        dialog.show();


    }
}
