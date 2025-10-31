package com.example.myapplication4.pager;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.myapplication4.IntroAdapter;
import com.example.myapplication4.MainActivity;
import com.example.myapplication4.Page1Fragment;
import com.example.myapplication4.Page2Fragment;
import com.example.myapplication4.Page3Fragment;
import com.example.myapplication4.R;
import com.example.myapplication4.databinding.ActivitySplashBinding;

import java.util.ArrayList;
import java.util.List;

public class SplashActivity extends AppCompatActivity {
    private ActivitySplashBinding binding;
    //声明fragments
    private List<Fragment> fragments = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
     //添加
        fragments.add(new Page1Fragment());
        fragments.add(new Page2Fragment());
        fragments.add(new Page3Fragment());
//创建
        IntroAdapter adapter = new IntroAdapter(this, fragments);
//绑定viewpager2
        binding.viewPager.setAdapter(adapter);

        binding.dotsIndicator.setViewPager2(binding.viewPager);
        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            finish();
        }, 6000);

    }
}
