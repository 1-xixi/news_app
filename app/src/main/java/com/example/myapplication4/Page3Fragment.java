package com.example.myapplication4;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.myapplication4.databinding.FragmentPage3Binding;


public class Page3Fragment extends Fragment {
private FragmentPage3Binding banding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        banding = FragmentPage3Binding.inflate(inflater,container,false);
        return banding.getRoot();


    }
}