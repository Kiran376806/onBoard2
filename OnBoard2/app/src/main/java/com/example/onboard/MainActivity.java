package com.example.onboard;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        AppCompatButton btnEmailSignup = findViewById(R.id.btnEmailSignup);
        LinearLayout btnGoogleSignup = findViewById(R.id.btnGoogleSignup);
        TextView txtSignIn = findViewById(R.id.txtSignIn);
        TextView txtTerms = findViewById(R.id.txtTerms);
        TextView txtPrivacy = findViewById(R.id.txtPrivacy);

        btnEmailSignup.setOnClickListener(v -> {
            Toast.makeText(this, "Email Signup Clicked", Toast.LENGTH_SHORT).show();
        });

        btnGoogleSignup.setOnClickListener(v -> {
            Toast.makeText(this, "Google Signup Clicked", Toast.LENGTH_SHORT).show();
        });

        txtSignIn.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SignupActivity.class));
        });

        txtTerms.setOnClickListener(v -> {
            Toast.makeText(this, "Terms & Conditions", Toast.LENGTH_SHORT).show();
        });

        txtPrivacy.setOnClickListener(v -> {
            Toast.makeText(this, "Privacy Policy", Toast.LENGTH_SHORT).show();
        });
    }
}