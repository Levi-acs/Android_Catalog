package com.example.catalog;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class TabActivity extends AppCompatActivity {

    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tab);

        viewPager = findViewById(R.id.pager);

        TabPagerAdapter pagerAdapter = new TabPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);
    }
}
