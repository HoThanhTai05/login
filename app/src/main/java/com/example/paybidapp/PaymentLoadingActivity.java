package com.example.paybidapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class PaymentLoadingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_loading);

        // Giả lập load 2 giây
        new Handler().postDelayed(() -> {
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        }, 2000);
    }
}