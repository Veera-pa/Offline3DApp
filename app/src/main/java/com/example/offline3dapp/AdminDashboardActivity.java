package com.example.offline3dapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {

    Button btnAddModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        btnAddModel = findViewById(R.id.btnAddModel);

        btnAddModel.setOnClickListener(v -> {
            // OPEN ADD MODEL SCREEN
            startActivity(new Intent(
                    AdminDashboardActivity.this,
                    AddModelActivity.class
            ));
        });
    }
}
