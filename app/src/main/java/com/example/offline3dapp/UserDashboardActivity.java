package com.example.offline3dapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class UserDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        Button btnViewModels;

        btnViewModels = findViewById(R.id.btnViewModels);

        btnViewModels.setOnClickListener(v -> {
            startActivity(new Intent(
                    UserDashboardActivity.this,
                    ModelListActivity.class
            ));
        });


}}
