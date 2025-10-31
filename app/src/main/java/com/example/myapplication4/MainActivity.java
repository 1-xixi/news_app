package com.example.myapplication4;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.myapplication4.databinding.ActivityMainBinding;
import com.example.myapplication4.pager.MainPagerAdapter;
import com.example.myapplication4.pager.MyFragment;
import com.example.myapplication4.pager.NewsFragment;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private String[] titles = {"新闻", "我的"};
    private List<Fragment> fragments = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        fragments.add(new NewsFragment());
        fragments.add(new MyFragment());

        MainPagerAdapter adapter = new MainPagerAdapter(this,fragments);
        binding.viewPager1.setAdapter(adapter);

        new TabLayoutMediator(binding.tabLayout1, binding.viewPager1,
                (tab, position) -> tab.setText(titles[position])
        ).attach();
    }
}