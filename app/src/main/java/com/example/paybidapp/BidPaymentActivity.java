package com.example.paybidapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class BidPaymentActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bid_payment);

        Button btnBuyNow = findViewById(R.id.btn_buy_now);
        btnBuyNow.setOnClickListener(v -> startActivity(new Intent(this, TransactionLoadingActivity.class)));
    }
}