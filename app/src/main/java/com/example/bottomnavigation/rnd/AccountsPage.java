package com.example.bottomnavigation.rnd;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bottomnavigation.R;


public class AccountsPage extends Fragment {

/*
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_accounts_page, container, false);
    }*/
@Override
public View onCreateView(LayoutInflater inflater, ViewGroup container,
                         Bundle savedInstanceState) {
    ((AppCompatActivity) requireActivity()).getSupportActionBar().show(); // Hide title bar
    return inflater.inflate(R.layout.fragment_accounts_page, container, false);
}

}