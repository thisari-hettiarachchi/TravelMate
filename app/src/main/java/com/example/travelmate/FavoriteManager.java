package com.example.travelmate;

import java.util.ArrayList;
import java.util.List;

public class FavoriteManager {
    private static FavoriteManager instance;
    private List<FavoriteItem> favoriteItems = new ArrayList<>();

    private FavoriteManager() {}

    public static synchronized FavoriteManager getInstance() {
        if (instance == null) {
            instance = new FavoriteManager();
        }
        return instance;
    }

    public void addFavorite(FavoriteItem item) {
        favoriteItems.add(item);
    }

    public void removeFavorite(FavoriteItem item) {
        favoriteItems.remove(item);
    }

    public List<FavoriteItem> getFavoriteItems() {
        return favoriteItems;
    }
    
    public boolean isFavorite(FavoriteItem item) {
        return favoriteItems.contains(item);
    }
}
