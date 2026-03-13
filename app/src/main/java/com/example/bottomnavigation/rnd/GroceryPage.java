package com.example.bottomnavigation.rnd;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.example.bottomnavigation.R;

import java.util.ArrayList;
import java.util.List;

public class GroceryPage extends Fragment {


   /* @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_grocery_page, container, false);
    }*/
 private RecyclerView recyclerView,rclv2,rclv3;
 private  ItemAdapter adapter,adapter3;private List<ItemModel> itemList,itemList2;
 private  ShopAdapter adapter2;private List<ShopItem> shopList;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        ((AppCompatActivity) requireActivity()).getSupportActionBar().hide(); // Hide title bar
        View view = inflater.inflate(R.layout.fragment_grocery_page, container, false);



        recyclerView = view.findViewById(R.id.popular_shops);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
        itemList = new ArrayList<>();
        itemList.add(new ItemModel(R.drawable.pandamart_logo, "pandamart\n(Chittagong)", "15-30 mins"));
        itemList.add(new ItemModel(R.drawable.agora, "Agora\n(Chittagong)", "Order for later"));
        itemList.add(new ItemModel(R.drawable.meenabazar, "Meena Bazar\n-Chittagong", "30-35 mins"));
        itemList.add(new ItemModel(R.drawable.bengalmeat, "Bengal Meat-GEC", "Order for later"));
        adapter = new ItemAdapter(this, itemList);
        recyclerView.setAdapter(adapter);


        rclv2 = view.findViewById(R.id.monthly_deals);
        rclv2.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        shopList = new ArrayList<>();
        shopList.add(new ShopItem(R.drawable.shop1, "Babul Store (Khulshi)", "Tk 41", "20-30 mins"));
        shopList.add(new ShopItem(R.drawable.shop2, "Ranguniya Pharmacy (Battery Goli)", "Tk 50", "30-45 mins"));
        shopList.add(new ShopItem(R.drawable.shp2, "Raju Medicine House (Chawkbazar)", "Tk 45", "30 mins"));
        shopList.add(new ShopItem(R.drawable.shop4, "Ohi Technology (Reazuddin Bazar)", "Tk 77", "40-50 mins"));
        adapter2 = new ShopAdapter(getActivity(), shopList);
        rclv2.setAdapter(adapter2);


        rclv3 = view.findViewById(R.id.items);
        rclv2.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        itemList2 = new ArrayList<>();
        itemList2.add(new ItemModel(R.drawable.item1, "Tk 128", "brightfarms Egg Brown Regular 12 Pieces"));
        itemList2.add(new ItemModel(R.drawable.item2, " Tk 95", "Surf Excel Synthetic Laundry Detergent Powder 500g"));
        itemList2.add(new ItemModel(R.drawable.item3, "Tk 120", "Aarong Sour Yoghurt 500g"));
        itemList2.add(new ItemModel(R.drawable.item4, "Tk 892", "Rupchanda Soybean Oil 5L"));
        itemList2.add(new ItemModel(R.drawable.item5, "Tk 190", "Ispahani Mirzapore Best Leaf Tea 400g"));
        adapter3 = new ItemAdapter(this, itemList2);
        rclv3.setAdapter(adapter3);




        return view; // Return the view object

    }


  /*  @Override
    public void onDestroyView() {
        super.onDestroyView();
        ((AppCompatActivity) requireActivity()).getSupportActionBar().show(); // Show title bar
    }*/
}