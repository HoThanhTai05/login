package com.example.paybidapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class TransactionLoadingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_loading);

        String amount = getIntent().getStringExtra("amount");

        new Handler().postDelayed(() -> {
            Intent intent = new Intent(this, TransactionSuccessActivity.class);
            intent.putExtra("amount", amount);
            startActivity(intent);
            finish();
        }, 2000);
    }
}