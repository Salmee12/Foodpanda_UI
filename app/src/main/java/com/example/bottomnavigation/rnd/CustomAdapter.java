package com.example.bottomnavigation.rnd;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bottomnavigation.R;

import java.util.List;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.ViewHolder> {

    private Fragment context;
    private List<Restaurant> restaurantList;

    public CustomAdapter(Fragment context, List<Restaurant> restaurantList) {
        this.context = context;
        this.restaurantList = restaurantList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context.getActivity()).inflate(R.layout.restaurant_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Restaurant restaurant = restaurantList.get(position);

        // Set Restaurant Image
        holder.restaurantImage.setImageResource(restaurant.getImageResId());

        // Set Coupon Text
        holder.couponText.setText(restaurant.getCouponText());

        // Set Restaurant Name
        holder.restaurantName.setText(restaurant.getName());

        // Set Food Type
        holder.foodType.setText(restaurant.getFoodType());

        // Set Delivery Time
        holder.deliveryTime.setText(restaurant.getDeliveryTime());
    }

    @Override
    public int getItemCount() {
        return restaurantList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView restaurantImage;
        TextView couponText, restaurantName, foodType, deliveryTime;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            restaurantImage = itemView.findViewById(R.id.restaurant_image);
            couponText = itemView.findViewById(R.id.discount_badge);
            restaurantName = itemView.findViewById(R.id.restaurant_name);
            foodType = itemView.findViewById(R.id.food_type);
            deliveryTime = itemView.findViewById(R.id.delivery_time);
        }
    }
}

