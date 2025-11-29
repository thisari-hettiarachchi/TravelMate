package com.example.travelmate;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bottom Navigation setup
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigation);

        // Set default selected item
        bottomNavigationView.setSelectedItemId(R.id.nav_home);

        // Handle item clicks
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                // Already in Home, do nothing
                return true;
            } else if (itemId == R.id.nav_search) {
                // Open SearchActivity
                Intent intent = new Intent(MainActivity.this, SearchActivity.class);
                startActivity(intent);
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
