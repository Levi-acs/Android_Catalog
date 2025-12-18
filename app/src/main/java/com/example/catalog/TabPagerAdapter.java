package com.example.catalog;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

@SuppressWarnings("deprecation")
public class TabPagerAdapter extends FragmentPagerAdapter {

    private static final int NUM_TABS = 3;

    public TabPagerAdapter(@NonNull FragmentManager fm) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        return new SimpleFragment(position);
    }

    @Override
    public int getCount() {
        return NUM_TABS;
    }
}
