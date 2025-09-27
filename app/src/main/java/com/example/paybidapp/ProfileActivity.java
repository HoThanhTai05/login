package com.example.paybidapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    private static final String TAG = "Profile";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Lấy dữ liệu từ SharedPreferences
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String firstName = prefs.getString("first_name", "Không có");
        String lastName = prefs.getString("last_name", "Thông tin");
        String email = prefs.getString("username", "example@email.com"); // Dùng "username" vì đã lưu email

        // Set vào TextView
        TextView tvProfileInfo = findViewById(R.id.tv_profile_info);
        tvProfileInfo.setText("Hồ sơ của bạn\nTên: " + firstName + " " + lastName + "\nEmail: " + email);

        Button btnStartBidding = findViewById(R.id.btn_start_bidding);
        if (btnStartBidding != null) {
            btnStartBidding.setOnClickListener(v -> {
                startActivity(new Intent(this, BidPaymentActivity.class));
            });
        } else {
            Log.e(TAG, "btn_start_bidding is null");
        }

        Log.d(TAG, "Profile screen loaded - Name: " + firstName + " " + lastName + ", Email: " + email);
    }
}