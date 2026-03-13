package com.example.bottomnavigation.rnd;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.bottomnavigation.R;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ShopAdapter extends RecyclerView.Adapter<ShopAdapter.ShopViewHolder> {

    private Context context;
    private List<ShopItem> shopList;

    public ShopAdapter(Context context, List<ShopItem> shopList) {
        this.context = context;
        this.shopList = shopList;
    }

    @Override
    public ShopViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.layout_shop, parent, false);
        return new ShopViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ShopViewHolder holder, int position) {
        ShopItem item = shopList.get(position);

        holder.shopImage.setImageResource(item.getImageResId());
        holder.shopTitle.setText(item.getShopTitle());
        holder.deliveryCharge.setText(item.getDeliveryCharge());
        holder.deliveryTime.setText(item.getDeliveryTime());
    }

    @Override
    public int getItemCount() {
        return shopList.size();
    }

    public static class ShopViewHolder extends RecyclerView.ViewHolder {
        ImageView shopImage;
        TextView shopTitle, deliveryCharge, deliveryTime;

        public ShopViewHolder(View itemView) {
            super(itemView);
            shopImage = itemView.findViewById(R.id.shop_image);
            shopTitle = itemView.findViewById(R.id.shop_title);
            deliveryCharge = itemView.findViewById(R.id.delivery_charge);
            deliveryTime = itemView.findViewById(R.id.delivery_time);
        }
    }
}
