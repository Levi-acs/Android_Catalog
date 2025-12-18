package com.example.catalog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class SimpleFragment extends Fragment {
    private int positon;

    public SimpleFragment(){}
    public SimpleFragment(int positon){
        this.positon = positon;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceStates){
        View rootView = inflater.inflate(R.layout.fragment_tab,container,false);
        TextView textView = (TextView) rootView.findViewById(R.id.item);
        textView.setText("View" + positon);

        return rootView;
    }
}
