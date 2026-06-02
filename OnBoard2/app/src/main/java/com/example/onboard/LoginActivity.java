package com.example.onboard;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private ImageView btnBack, btnEye;
    private TextView txtForgotPassword;
    private AppCompatButton btnLogin, btnSignup;

    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // Initialize Views
        btnBack = findViewById(R.id.btnBack);
        btnEye = findViewById(R.id.btnEye);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        txtForgotPassword = findViewById(R.id.txtForgotPassword);

        btnLogin = findViewById(R.id.btnLogin);
        btnSignup = findViewById(R.id.btnSignup);

        // Back Button
        btnBack.setOnClickListener(v -> finish());

        // Login Button
        btnLogin.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty()) {
                etEmail.setError("Enter Email");
                etEmail.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                etPassword.setError("Enter Password");
                etPassword.requestFocus();
                return;
            }

            Toast.makeText(LoginActivity.this,
                    "Login Successful",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    LoginActivity.this,
                    HomeScreen.class);

            startActivity(intent);

            finish();
        });

        // Sign Up Button
        btnSignup.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    SignupActivity.class);

            startActivity(intent);
        });

        // Forgot Password
        txtForgotPassword.setOnClickListener(v -> {

            Toast.makeText(LoginActivity.this,
                    "Forgot Password Clicked",
                    Toast.LENGTH_SHORT).show();
        });

        // Show / Hide Password
        btnEye.setOnClickListener(v -> {

            if (isPasswordVisible) {

                etPassword.setInputType(
                        InputType.TYPE_CLASS_TEXT |
                                InputType.TYPE_TEXT_VARIATION_PASSWORD);

                btnEye.setImageResource(R.drawable.lock);

            } else {

                etPassword.setInputType(
                        InputType.TYPE_CLASS_TEXT |
                                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);

                btnEye.setImageResource(R.drawable.lock);
            }

            isPasswordVisible = !isPasswordVisible;

            etPassword.setSelection(
                    etPassword.getText().length());
        });
    }
}