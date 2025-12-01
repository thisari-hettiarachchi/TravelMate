package com.example.travelmate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CountryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_country);

        // Get country name from Intent
        String countryName = getIntent().getStringExtra("country_name");
        TextView countryTextView = findViewById(R.id.countryName);
        countryTextView.setText(countryName);

        // Back icon: Go to MainActivity
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(v -> {
            Intent intent = new Intent(CountryActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
