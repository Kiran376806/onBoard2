package com.example.onboard;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class SignupActivity extends AppCompatActivity {

    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        ImageView btnBack = findViewById(R.id.btnBack);
        ImageView btnEye = findViewById(R.id.btnEye);

        EditText etName = findViewById(R.id.etName);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);

        AppCompatButton btnSignup = findViewById(R.id.btnSignup);
        AppCompatButton btnLogin = findViewById(R.id.btnLogin);

        btnBack.setOnClickListener(v -> finish());

        btnSignup.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if(name.isEmpty()){
                etName.setError("Enter Name");
                etName.requestFocus();
                return;
            }

            if(email.isEmpty()){
                etEmail.setError("Enter Email");
                etEmail.requestFocus();
                return;
            }

            if(password.isEmpty()){
                etPassword.setError("Enter Password");
                etPassword.requestFocus();
                return;
            }

            Toast.makeText(SignupActivity.this,
                    "Signup Successful",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    SignupActivity.this,
                    HomeScreen.class);

            startActivity(intent);
            finish();
        });

        btnLogin.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SignupActivity.this,
                    LoginActivity.class);

            startActivity(intent);
        });

        btnEye.setOnClickListener(v -> {

            if(isPasswordVisible){

                etPassword.setInputType(
                        InputType.TYPE_CLASS_TEXT |
                                InputType.TYPE_TEXT_VARIATION_PASSWORD);

            }else{

                etPassword.setInputType(
                        InputType.TYPE_CLASS_TEXT |
                                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            }

            isPasswordVisible = !isPasswordVisible;

            etPassword.setSelection(
                    etPassword.getText().length());
        });
    }
}