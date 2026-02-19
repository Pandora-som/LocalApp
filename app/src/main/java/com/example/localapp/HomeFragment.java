package com.example.localapp;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class HomeFragment extends Fragment {
    Button breakfast_Btn, lunch_Btn, dinner_Btn, dranikiBtn, fetuchiniBtn, pelmeniBtn;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);
        breakfast_Btn = view.findViewById(R.id.btn_breakfast);
        lunch_Btn = view.findViewById(R.id.btn_lunch);
        dinner_Btn = view.findViewById(R.id.btn_dinner);

        dranikiBtn = view.findViewById(R.id.draniki_btn);
        fetuchiniBtn = view.findViewById(R.id.fetuchini_btn);
        pelmeniBtn = view.findViewById(R.id.pelmeni_btn);

        breakfast_Btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dranikiBtn.setVisibility(View.VISIBLE);
                fetuchiniBtn.setVisibility(View.GONE);
                pelmeniBtn.setVisibility(View.GONE);
            }
        });
        lunch_Btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dranikiBtn.setVisibility(View.GONE);
                fetuchiniBtn.setVisibility(View.VISIBLE);
                pelmeniBtn.setVisibility(View.GONE);
            }
        });
        dinner_Btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dranikiBtn.setVisibility(View.GONE);
                fetuchiniBtn.setVisibility(View.GONE);
                pelmeniBtn.setVisibility(View.VISIBLE);
            }
        });
        dranikiBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                setCurrentFragment(new BreakfastFragment());
            }
        });
        fetuchiniBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                setCurrentFragment(new LunchFragment());
            }
        });
        pelmeniBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                setCurrentFragment(new DinnerFragment());
            }
        });
        return view;
    }
    private void setCurrentFragment(Fragment fragment) {
        getParentFragmentManager().beginTransaction()
                .replace(R.id.flFragment, fragment)
                .addToBackStack(null)
                .commit();
    }
}