package com.example.catalog;

import android.os.Bundle;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;

@SuppressWarnings("deprecation")
public class TabActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private ActionBar actionBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tab);

        viewPager = findViewById(R.id.pager);

        FragmentManager fm = getSupportFragmentManager();
        TabPagerAdapter pagerAdapter = new TabPagerAdapter(fm);
        viewPager.setAdapter(pagerAdapter);

        actionBar = getSupportActionBar();
        if (actionBar == null) return;

        actionBar.setNavigationMode(ActionBar.NAVIGATION_MODE_TABS);

        SimpleTabListener listener = new SimpleTabListener(viewPager);

        actionBar.addTab(
                actionBar.newTab()
                        .setText(R.string.top_sellers)
                        .setTabListener(listener));

        actionBar.addTab(
                actionBar.newTab()
                        .setText(R.string.new_arrivals)
                        .setTabListener(listener));

        actionBar.addTab(
                actionBar.newTab()
                        .setText(R.string.off)
                        .setTabListener(listener));

        viewPager.addOnPageChangeListener(
                new ViewPager.SimpleOnPageChangeListener() {
                    @Override
                    public void onPageSelected(int position) {
                        actionBar.setSelectedNavigationItem(position);
                    }
                });
    }
}
