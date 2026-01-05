package com.example.offline3dapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this,
                            "Please enter all details", Toast.LENGTH_SHORT).show();
                    return;
                }

                // ADMIN LOGIN
                if (username.equals("admin") && password.equals("admin123")) {
                    Toast.makeText(LoginActivity.this,
                            "Admin Login Successful", Toast.LENGTH_SHORT).show();

                    startActivity(new Intent(LoginActivity.this,
                            AdminDashboardActivity.class));
                    finish();
                }

                // USER LOGIN
                else if (username.equals("user") && password.equals("user123")) {
                    Toast.makeText(LoginActivity.this,
                            "User Login Successful", Toast.LENGTH_SHORT).show();

                    startActivity(new Intent(LoginActivity.this,
                            UserDashboardActivity.class));
                    finish();
                }

                // INVALID LOGIN
                else {
                    Toast.makeText(LoginActivity.this,
                            "Invalid Username or Password", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
