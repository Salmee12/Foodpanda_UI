package com.example.bottomnavigation.rnd;

public class ItemModel {
    private int imageResId;
    private String title;
    private String subtitle;

    public ItemModel(int imageResId, String title, String subtitle) {
        this.imageResId = imageResId;
        this.title = title;
        this.subtitle = subtitle;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }
}
