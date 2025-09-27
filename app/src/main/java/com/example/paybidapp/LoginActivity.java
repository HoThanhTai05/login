package com.example.paybidapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private static final String TAG = "Login";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUsername = findViewById(R.id.et_username);
        EditText etPassword = findViewById(R.id.et_password);
        Button btnLogin = findViewById(R.id.btn_login);
        TextView tvCreate = findViewById(R.id.tv_create_account);

        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String savedUser = prefs.getString("username", "");
        String savedPass = prefs.getString("password", "");

        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            Log.d(TAG, "Input data - Username: " + user + ", Password: " + pass);
            Log.d(TAG, "Saved data - Username: " + savedUser + ", Password: " + savedPass);

            if (user.equals(savedUser) && pass.equals(savedPass) && !savedUser.isEmpty()) {
                String paymentKey = "payment_method_" + user;
                String paymentMethod = prefs.getString(paymentKey, "");
                Log.d(TAG, "payment_method for " + user + ": " + paymentMethod);
                if (paymentMethod.isEmpty()) {
                    startActivity(new Intent(this, PaymentSetupActivity.class));
                } else {
                    startActivity(new Intent(this, PaymentLoadingActivity.class));
                }
                finish();
            } else {
                Log.d(TAG, "Login failed - Input does not match saved data");
                Toast.makeText(this, "Sai thông tin", Toast.LENGTH_SHORT).show();
            }
        });

        tvCreate.setOnClickListener(v -> startActivity(new Intent(this, CreateAccountActivity.class)));
    }
}