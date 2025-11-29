package com.example.travelmate;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SearchActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        // Bottom Navigation setup
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigation);

        // Set the selected item to search
        bottomNavigationView.setSelectedItemId(R.id.nav_search);

        // Handle bottom navigation clicks
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                finish(); // Go back to home (or start HomeActivity)
                return true;
            } else if (itemId == R.id.nav_search) {
                // Already in search
                return true;
            } else if (itemId == R.id.nav_favorites) {
                // TODO: Open Favorites activity
                return true;
            } else if (itemId == R.id.nav_profile) {
                // TODO: Open Profile activity
                return true;
            }
            return false;
        });
    }
}
