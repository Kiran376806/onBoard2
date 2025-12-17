package com.example.meditrack;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.meditrack.MainActivity;
import com.example.meditrack.R;
import com.example.meditrack.database.DBHelper;
import com.example.meditrack.session.SessionManager;

public class login_signup extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etPassword ;
    Button btnLogin, btnSignup;
    TextView switchLogin, switchSignup;
    ImageView eye;

    DBHelper db;
    SessionManager session;
    boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_login_signup);

        db = new DBHelper(this);
        session = new SessionManager(this);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnSignup = findViewById(R.id.btnSignup);
        switchLogin = findViewById(R.id.switchLogin);
        switchSignup = findViewById(R.id.switchSignup);
        eye = findViewById(R.id.eyeToggle);


        showLogin();

        switchSignup.setOnClickListener(v -> showSignup());
        switchLogin.setOnClickListener(v -> showLogin());

        eye.setOnClickListener(v -> togglePassword());

        btnSignup.setOnClickListener(v -> signup());
        btnLogin.setOnClickListener(v -> login());
    }

    void showLogin() {
        etName.setVisibility(View.GONE);
        etPhone.setVisibility(View.GONE);
        btnSignup.setVisibility(View.GONE);
        btnLogin.setVisibility(View.VISIBLE);
    }

    void showSignup() {
        etName.setVisibility(View.VISIBLE);
        etPhone.setVisibility(View.VISIBLE);
        btnSignup.setVisibility(View.VISIBLE);
        btnLogin.setVisibility(View.GONE);
    }

    void togglePassword() {
        if (isPasswordVisible) {
            etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            eye.setImageResource(R.drawable.eye_close);
        } else {
            etPassword.setInputType(InputType.TYPE_CLASS_TEXT);
            eye.setImageResource(R.drawable.eye_open);
        }
        isPasswordVisible = !isPasswordVisible;
        etPassword.setSelection(etPassword.length());
    }

    boolean validPassword(String p) {
        return p.matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&]).{8,}$");
    }

    void signup() {
        String name = etName.getText().toString();
        String email = etEmail.getText().toString();
        String phone = etPhone.getText().toString();
        String pass = etPassword.getText().toString();


        if (!validPassword(pass)) {
            Toast.makeText(this,
                    "Password must contain alphabet, number & symbol",
                    Toast.LENGTH_LONG).show();
            return;
        }

        if (db.userExists(email)) {
            Toast.makeText(this, "User already exists", Toast.LENGTH_SHORT).show();
            return;
        }

        db.registerUser(name, email, phone, pass );
        Toast.makeText(this, "Signup successful. Please login.", Toast.LENGTH_SHORT).show();
        showLogin();
    }

    void login() {
        Cursor c = db.loginUser(
                etEmail.getText().toString(),
                etPassword.getText().toString()
        );

        if (c.moveToFirst()) {
            session.saveUser(
                    c.getString(1),
                    c.getString(2),
                    c.getString(3)
            );

            String email = etEmail.getText().toString().trim();

            SharedPreferences sp = getSharedPreferences("user_session", MODE_PRIVATE);
            sp.edit()
                    .putString("email", email)
                    .apply();
            Log.d("LOGIN_DEBUG", "Saved email = " + email);


            startActivity(new Intent(this, MainActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
        }


    }
}
