package com.example.myapplication4;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.myapplication4.pager.SplashActivity;

import java.util.List;

public class IntroAdapter extends FragmentStateAdapter {
    List<Fragment> fragments;

    public IntroAdapter(@NonNull SplashActivity fa, List<Fragment> fragments){
        super(fa);
        this.fragments=fragments;
    }


    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragments.get(position);
    }

    @Override
    public int getItemCount() {
        return fragments.size();
    }
}
