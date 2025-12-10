package com.example.travelmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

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
            intent.putExtra("country_image", R.drawable.srilanka);
            intent.putExtra("country_location", "Sri Lanka");
            startActivity(intent);
        });

        // Click listener for India card
        View indiaCard = findViewById(R.id.countryIndia);
        indiaCard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Country2Activity.class);
            startActivity(intent);
        });

        // Click listener for Japan card
        View japanCard = findViewById(R.id.countryJapan);
        japanCard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Country3Activity.class);
            startActivity(intent);
        });

        // Click listener for America card
        View americaCard = findViewById(R.id.countryAmerica);
        americaCard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Country4Activity.class);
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
                    // You may want to pass a default image and location as well
                    startActivity(intent);
                }
                return true;
            }
            return false;
        });

        // Favorite icons
        findViewById(R.id.fav_icon_ella).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Ella", R.drawable.ella, "Ella, Sri Lanka")));
        findViewById(R.id.fav_icon_maldives).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Maldives", R.drawable.maldives, "Maldives")));
    }

    private void toggleFavorite(ImageView imageView, FavoriteItem item) {
        if (FavoriteManager.getInstance().isFavorite(item)) {
            FavoriteManager.getInstance().removeFavorite(item);
            imageView.setImageResource(R.drawable.favourite);
            Toast.makeText(this, item.getItemName() + " removed from favorites", Toast.LENGTH_SHORT).show();
        } else {
            FavoriteManager.getInstance().addFavorite(item);
            imageView.setImageResource(R.drawable.favourite1);
            Toast.makeText(this, item.getItemName() + " added to favorites", Toast.LENGTH_SHORT).show();
        }
    }
}
