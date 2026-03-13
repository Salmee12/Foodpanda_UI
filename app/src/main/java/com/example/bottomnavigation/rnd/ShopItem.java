package com.example.bottomnavigation.rnd;

public class ShopItem {
    private int imageResId;
    private String shopTitle;
    private String deliveryCharge;
    private String deliveryTime;

    public ShopItem(int imageResId, String shopTitle, String deliveryCharge, String deliveryTime) {
        this.imageResId = imageResId;
        this.shopTitle = shopTitle;
        this.deliveryCharge = deliveryCharge;
        this.deliveryTime = deliveryTime;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getShopTitle() {
        return shopTitle;
    }

    public String getDeliveryCharge() {
        return deliveryCharge;
    }

    public String getDeliveryTime() {
        return deliveryTime;
    }
}
