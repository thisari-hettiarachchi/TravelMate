package com.example.travelmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_home);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_search) {
                startActivity(new Intent(this, SearchActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_favorites) {
                startActivity(new Intent(this, FavouriteActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                finish();
                return true;
            }

            return false;
        });

        // Click listener for Sri Lanka card
        View sriLankaCard = findViewById(R.id.countrySriLanka);
        sriLankaCard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CountryActivity.class);
            intent.putExtra("country_name", "Sri Lanka");
            startActivity(intent);
        });

        // Click listener for Beach card
        View beachCard = findViewById(R.id.categoryBeach);
        beachCard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CategoryBeachActivity.class);
            startActivity(intent);
        });

        EditText searchEditText = findViewById(R.id.search);
        searchEditText.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                String countryName = searchEditText.getText().toString().trim();
                if (!countryName.isEmpty()) {
                    Intent intent = new Intent(MainActivity.this, CountryActivity.class);
                    intent.putExtra("country_name", countryName);
                    startActivity(intent);
                }
                return true;
            }
            return false;
        });
    }
}
