package com.example.paybidapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PaymentSetupActivity extends AppCompatActivity {
    private static final String TAG = "PaymentSetup";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_setup);

        RadioGroup rgPayment = findViewById(R.id.rg_payment);
        Button btnSubmit = findViewById(R.id.btn_submit);

        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String username = prefs.getString("username", "");

        btnSubmit.setOnClickListener(v -> {
            int selected = rgPayment.getCheckedRadioButtonId();
            if (selected != -1) {
                SharedPreferences.Editor editor = prefs.edit();
                String method = "";
                if (selected == R.id.rb_basic) method = "Basic";
                else if (selected == R.id.rb_stripe) method = "Stripe";
                else if (selected == R.id.rb_credit) method = "Credit";
                String paymentKey = "payment_method_" + username;
                editor.putString(paymentKey, method);
                editor.apply();
                Log.d(TAG, "Saved payment_method for " + username + ": " + method);

                startActivity(new Intent(this, PaymentConfirmationActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Vui lòng chọn phương thức", Toast.LENGTH_SHORT).show();
            }
        });
    }
}