package com.example.bottomnavigation.rnd;

public class Restaurant {
    private int imageResId;
    private String couponText, name, foodType, deliveryTime;

    public Restaurant(int imageResId, String couponText, String name, String foodType, String deliveryTime) {
        this.imageResId = imageResId;
        this.couponText = couponText;
        this.name = name;
        this.foodType = foodType;
        this.deliveryTime = deliveryTime;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getCouponText() {
        return couponText;
    }

    public String getName() {
        return name;
    }

    public String getFoodType() {
        return foodType;
    }

    public String getDeliveryTime() {
        return deliveryTime;
    }
}
