package com.example.meditrack.ui;

import android.app.Dialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;

import com.example.meditrack.R;
import com.example.meditrack.database.DBHelper;
import com.example.meditrack.login_signup;
import com.example.meditrack.session.SessionManager;

public class profile extends Fragment {

    TextView tvName, tvEmail, tvPhone, tvPharmacy;
    TextView btnEditProfile, btnLogout, tvAbout, tvHelp;
    Switch switchDark;
    DBHelper db;
    SessionManager session;

    private String userEmail = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Init views
        tvName = view.findViewById(R.id.tvName);
        tvEmail = view.findViewById(R.id.tvEmail);
        tvPhone = view.findViewById(R.id.tvPhone);
        tvPharmacy = view.findViewById(R.id.tvPharmacy);

        btnEditProfile = view.findViewById(R.id.btnEditProfile);
        btnLogout = view.findViewById(R.id.btnLogout);
        switchDark = view.findViewById(R.id.switchDark);
        tvAbout = view.findViewById(R.id.tvAbout);
        tvHelp = view.findViewById(R.id.tvHelp);

        db = new DBHelper(requireContext());
        session = new SessionManager(requireContext());

        loadUser();
        setupDarkMode();

        // Click listeners
        btnEditProfile.setOnClickListener(v -> showEditProfileDialog());
        btnLogout.setOnClickListener(v -> {
            session.logout();
            startActivity(new Intent(getActivity(), login_signup.class));
            getActivity().finish();
        });

        tvAbout.setOnClickListener(v -> showInfoDialog("About",
                "MediTrack App v1.0\n\nThis app helps you track medicines and manage your pharmacy profile easily."));

        tvHelp.setOnClickListener(v -> showInfoDialog("Help & Support",
                "For support, contact us at support@meditrack.com or call +91 9876543210."));

        return view;
    }

    private void loadUser() {
        Cursor c = db.getUser();
        if (c != null && c.moveToFirst()) {
            int indexName = c.getColumnIndex("name");
            int indexEmail = c.getColumnIndex("email");
            int indexPhone = c.getColumnIndex("phone");
            int indexPharmacy = c.getColumnIndex("pharmacy");

            if (indexName >= 0) tvName.setText(c.getString(indexName));
            if (indexEmail >= 0) {
                userEmail = c.getString(indexEmail);
                tvEmail.setText(userEmail);
            }
            if (indexPhone >= 0) tvPhone.setText(c.getString(indexPhone));
            if (indexPharmacy >= 0) tvPharmacy.setText(c.getString(indexPharmacy));
        }
        if (c != null) c.close();
    }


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
            dialog.getWindow().setLayout(width, height); // FULL SCREEN
        }

        EditText etName = dialog.findViewById(R.id.etName);
        EditText etPhone = dialog.findViewById(R.id.etPhone);
        EditText etPharmacy = dialog.findViewById(R.id.etPharmacy);
        TextView btnSave = dialog.findViewById(R.id.btnSave);

        etName.setText(tvName.getText().toString());
        etPhone.setText(tvPhone.getText().toString());
        etPharmacy.setText(tvPharmacy.getText().toString());

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String pharmacy = etPharmacy.getText().toString().trim();

            if (!name.isEmpty() && !phone.isEmpty() && !pharmacy.isEmpty()) {
                boolean updated = db.updateUser(userEmail, name, phone, pharmacy);
                if (updated) loadUser(); // refresh UI
                dialog.dismiss();
            }
        });

        dialog.show();
    }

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
            dialog.getWindow().setLayout(width, (int)(height * 0.6));
        }

        TextView tvTitle = dialog.findViewById(R.id.tvTitle);
        TextView tvMessage = dialog.findViewById(R.id.tvMessage);
        TextView btnClose = dialog.findViewById(R.id.btnClose);

        tvTitle.setText(title);
        tvMessage.setText(message);

        btnClose.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }
}
