package com.example.myapplication4.pager;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.example.myapplication4.R;
import com.example.myapplication4.databinding.FragmentMyBinding;

public class MyFragment extends Fragment {

    private FragmentMyBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentMyBinding.inflate(inflater,container,false);
        String imageUrl="https://img.ixintu.com/download/jpg/201911/e25b904bc42a74d7d77aed81e66d772c.jpg!con";
        Glide.with(this)
                .load(imageUrl)
                .placeholder(R.drawable.pic2)
                .error(R.drawable.pic1)
                .thumbnail(0.1f) // 先加载一个10%尺寸的小图，过渡更流畅
                .transition(DrawableTransitionOptions.withCrossFade()) // 淡入淡出
                .into(binding.image);
              return binding.getRoot();


    }

}