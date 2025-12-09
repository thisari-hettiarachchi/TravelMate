package com.example.travelmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CountryActivity extends AppCompatActivity implements View.OnClickListener {

    private String countryName;
    private int countryImage;
    private String countryLocation;
    private ImageView favIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_country);

        // Get country data from Intent
        Intent intent = getIntent();
        countryName = intent.getStringExtra("country_name");
        countryImage = intent.getIntExtra("country_image", 0);
        countryLocation = intent.getStringExtra("country_location");

        TextView countryTextView = findViewById(R.id.countryName);
        countryTextView.setText(countryName);

        // Back icon: Go to MainActivity
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(v -> {
            Intent mainIntent = new Intent(CountryActivity.this, MainActivity.class);
            startActivity(mainIntent);
            finish();
        });

        // Favorite icon
        favIcon = findViewById(R.id.fav_icon);
        favIcon.setOnClickListener(this);

        // Initialize favorite icon state
        if (countryName != null && countryLocation != null) {
            FavoriteItem favoriteItem = new FavoriteItem(countryName, countryImage, countryLocation);
            if (FavoriteManager.getInstance().isFavorite(favoriteItem)) {
                favIcon.setImageResource(R.drawable.favourite1); // Already favorite
            } else {
                favIcon.setImageResource(R.drawable.favourite); // Not favorite
            }
        }
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.fav_icon) {
            if (countryName != null && countryLocation != null) {
                FavoriteItem favoriteItem = new FavoriteItem(countryName, countryImage, countryLocation);
                toggleFavorite((ImageView) v, favoriteItem);
            }
        }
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
