package com.example.bottomnavigation.rnd;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
//import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
//import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

import com.example.bottomnavigation.R;


public class HomePage extends Fragment {
    private RecyclerView recyclerView,recyclerView2,recyclerView3;
    private CustomAdapter adapter,adapter2,adapter3;
    private List<Restaurant> restaurantList,restaurantList2,restaurantList3;
    SearchView search;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        ((AppCompatActivity) requireActivity()).getSupportActionBar().hide(); // Hide title bar

        // Inflate the layout and store the view reference
        View view = inflater.inflate(R.layout.fragment_home_page, container, false);

        search =  view.findViewById(R.id.search_view);

        recyclerView = view.findViewById(R.id.recycler_order_again); // Use 'view' instead of direct findViewById

        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));

        restaurantList = new ArrayList<>();
        restaurantList.add(new Restaurant(R.drawable.chillox, "Tk. 200 off: pandanao", "Chillox - Chittagong", "৳৳ . Burgers", "30 min"));
        restaurantList.add(new Restaurant(R.drawable.pizzahut, "Buy 1 Get 1 Free", "Pizza Hut", "৳৳ . Pizza", "40 min"));
        restaurantList.add(new Restaurant(R.drawable.barcode, "20% Off on Orders", "Barcode Cafe", "৳৳ . Meals", "25 min"));

        adapter = new CustomAdapter(this, restaurantList);
        recyclerView.setAdapter(adapter);

        recyclerView2 = view.findViewById(R.id.recycler_free_delivery); // Use 'view' instead of direct findViewById

        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));

        restaurantList2 = new ArrayList<>();
        restaurantList2.add(new Restaurant(R.drawable.chillox, "Tk. 200 off: pandanao", "Chillox - Chittagong", "৳৳ . Burgers", "30 min"));
       restaurantList2.add(new Restaurant(R.drawable.barcode, "20% Off on Orders", "Barcode Cafe", "৳৳ . Meals", "25 min"));
        restaurantList2.add(new Restaurant(R.drawable.pizzahut, "Buy 1 Get 1 Free", "Pizza Hut", "৳৳ . Pizza", "40 min"));

        adapter2 = new CustomAdapter(this, restaurantList);
        recyclerView2.setAdapter(adapter2);

        recyclerView3 = view.findViewById(R.id.recycler_recommended); // Use 'view' instead of direct findViewById

        recyclerView3.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));

        restaurantList3 = new ArrayList<>();
        restaurantList3.add(new Restaurant(R.drawable.pizzahut, "Buy 1 Get 1 Free", "Pizza Hut", "৳৳ . Pizza", "40 min"));
        restaurantList3.add(new Restaurant(R.drawable.chillox, "Tk. 200 off: pandanao", "Chillox - Chittagong", "৳৳ . Burgers", "30 min"));
        restaurantList3.add(new Restaurant(R.drawable.barcode, "20% Off on Orders", "Barcode Cafe", "৳৳ . Meals", "25 min"));

        adapter3 = new CustomAdapter(this, restaurantList);
        recyclerView3.setAdapter(adapter3);

        search.setOnSearchClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(),SearchPage.class);
            }
        });

        return view; // Return the view object
    }


   /* @Override
    public void onDestroyView() {
        super.onDestroyView();
        ((AppCompatActivity) requireActivity()).getSupportActionBar().show(); // Show title bar
    }*/


}