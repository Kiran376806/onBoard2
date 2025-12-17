package com.example.auracon.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.auracon.R;

public class project1_activity extends AppCompatActivity {

    private Button btnEnquiry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_project1); // your XML filename

        // Initialize views
        btnEnquiry = findViewById(R.id.btnEnquiry);

        // Enquiry button click
        btnEnquiry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(project1_activity.this, "Enquiry Submitted!", Toast.LENGTH_SHORT).show();
                // Example: start enquiry form activity
                // Intent intent = new Intent(ProjectDetailsActivity.this, EnquiryFormActivity.class);
                // startActivity(intent);
            }
        });

        // View Location click (first give id in XML to "View Location" TextView)
        // Example:
        // <TextView
        //     android:id="@+id/tvViewLocation"
        //     ... />



        }
    }
