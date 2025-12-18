package com.example.catalog;

import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

public class SimpleTabListener implements ActionBar.TabListener {
    private	ViewPager	viewPager;
    public	SimpleTabListener(ViewPager viewPager) {
        this.viewPager	=	viewPager;
    }
    @Override
    public	void	onTabSelected(ActionBar.Tab tab, FragmentTransaction ft){
        viewPager.setCurrentItem(tab.getPosition());
    }
    @Override
    public	void	onTabUnselected(ActionBar.Tab tab, FragmentTransaction	ft){
    }
    @Override
    public	void	onTabReselected(ActionBar.Tab tab, FragmentTransaction	ft){
    }
}