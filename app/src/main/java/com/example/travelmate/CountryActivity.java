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
        favIcon = findViewById(R.id.countryFavouriteIcon);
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

        // Favorite icons
        findViewById(R.id.fav_icon_colombo).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Colombo", R.drawable.colombo, "Western Province, Sri Lanka")));
        findViewById(R.id.fav_icon_galle).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Galle", R.drawable.galle, "Southern Province, Sri Lanka")));
        findViewById(R.id.fav_icon_kandy).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Kandy", R.drawable.kandy, "Central Province, Sri Lanka")));
        findViewById(R.id.fav_icon_sigiriya).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Sigiriya", R.drawable.sigiriya, "Central Province, Sri Lanka")));
        findViewById(R.id.fav_icon_kandalama).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Heritance Kandalama", R.drawable.kandalama, "Dambulla, Sri Lanka")));
        findViewById(R.id.fav_icon_hsigiriya).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Hotel Sigiriya", R.drawable.hsigiriya, "Sigiriya, Sri Lanka")));
        findViewById(R.id.fav_icon_kingsbury).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("The Kingsbury Hotel", R.drawable.kings, "Colombo, Sri Lanka")));
        findViewById(R.id.fav_icon_jetwing).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Jetwing Lighthouse", R.drawable.jetwing, "Galle, Sri Lanka")));
        findViewById(R.id.fav_icon_tooth).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Temple of the Sacred Tooth Relic", R.drawable.tooth, "Kandy, Sri Lanka")));
        findViewById(R.id.fav_icon_pidurangala).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Pidurangala Rock", R.drawable.pidurangala, "Sigiriya, Sri Lanka")));
        findViewById(R.id.fav_icon_treehill).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Coconut Tree Hill", R.drawable.treehill, "Mirissa, Sri Lanka")));
        findViewById(R.id.fav_icon_yala).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Yala National Park Safari", R.drawable.yala, "Yala, Sri Lanka")));
        findViewById(R.id.fav_icon_knuckles).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Knuckles Mountain Range", R.drawable.knuckles, "Kandy, Sri Lanka")));
        findViewById(R.id.fav_icon_rafting).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("White Water Rafting", R.drawable.rafting, "Kitulgala, Sri Lanka")));
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.countryFavouriteIcon) {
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
