package com.example.travelmate;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CountryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_country);

        // Get the country name from intent
        String countryName = getIntent().getStringExtra("country_name");

        TextView countryTextView = findViewById(R.id.countryName);
        countryTextView.setText(countryName);
    }
}
