package com.example.travelmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CategoryBeachActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_beach);

        // Back icon: Go back to MainActivity
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(v -> {
            Intent intent = new Intent(CategoryBeachActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // Favorite icons
        findViewById(R.id.fav_icon_arugambay).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Arugam Bay", R.drawable.arugambay, "Ampara, Sri Lanka")));
        findViewById(R.id.fav_icon_clearwater).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Clearwater Beach", R.drawable.clearwater, "Florida, USA")));
        findViewById(R.id.fav_icon_unawatuna).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Unawatuna", R.drawable.unawatuna, "Galle, Sri Lanka")));
        findViewById(R.id.fav_icon_dolphin).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Dolphin Watching", R.drawable.dolphin, "Veligandu, Maldives")));
        findViewById(R.id.fav_icon_snorkeling).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Snorkeling", R.drawable.snorkeling, "Mirissa Beach, Sri Lanka")));
        findViewById(R.id.fav_icon_surfing).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Surfing", R.drawable.surfing, "Kuta Beach, Bali")));
        findViewById(R.id.fav_icon_kayak).setOnClickListener(v -> toggleFavorite((ImageView) v, new FavoriteItem("Glass Kayak", R.drawable.kayak, "South Beach, Miami")));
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
