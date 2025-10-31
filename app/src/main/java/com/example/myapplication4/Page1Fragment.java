package com.example.myapplication4;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.myapplication4.databinding.FragmentPage1Binding;

public class Page1Fragment extends Fragment {
    private FragmentPage1Binding binding;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentPage1Binding.inflate(inflater,container,false);
                return binding.getRoot();


    }
}