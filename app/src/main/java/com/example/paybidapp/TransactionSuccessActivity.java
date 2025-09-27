package com.example.paybidapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TransactionSuccessActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_success);

        String amount = getIntent().getStringExtra("amount") != null ? getIntent().getStringExtra("amount") : "40";
        String time = "01:14 PM, 27/09/2025"; // Lấy từ current date
        String txId = "TX123456"; // Giả lập

        TextView tvDetails = findViewById(R.id.tv_transaction_details);
        tvDetails.setText("Số tiền: $" + amount + "\nThời gian: " + time + "\nMã giao dịch: " + txId);

        Button btnBack = findViewById(R.id.btn_back_to_profile);
        btnBack.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        });
    }
}