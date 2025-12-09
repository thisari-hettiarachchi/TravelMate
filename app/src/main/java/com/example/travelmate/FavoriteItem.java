package com.example.travelmate;

import java.util.Objects;

public class FavoriteItem {
    private String itemName;
    private int itemImage;
    private String itemLocation;

    public FavoriteItem(String itemName, int itemImage, String itemLocation) {
        this.itemName = itemName;
        this.itemImage = itemImage;
        this.itemLocation = itemLocation;
    }

    public String getItemName() {
        return itemName;
    }

    public int getItemImage() {
        return itemImage;
    }

    public String getItemLocation() {
        return itemLocation;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FavoriteItem that = (FavoriteItem) o;
        return itemImage == that.itemImage &&
                Objects.equals(itemName, that.itemName) &&
                Objects.equals(itemLocation, that.itemLocation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemName, itemImage, itemLocation);
    }
}
