package com.my.finalproject;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabLayout;

public class Menu extends AppCompatActivity implements TabLayout.OnTabSelectedListener {

    View[] pages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        TabLayout tab = findViewById(R.id.tab_layout);
        pages = new View[] {
                findViewById(R.id.page_bento),
                findViewById(R.id.page_rice),
                findViewById(R.id.page_noodle),
                findViewById(R.id.page_soup),
                findViewById(R.id.page_sides),
                findViewById(R.id.page_specials)
        };

        tab.addOnTabSelectedListener(this);
    }

    @Override
    public void onTabSelected(TabLayout.Tab tab) {
        for (int i = 0; i < pages.length; i++) {
            pages[i].setVisibility(tab.getPosition() == i ? View.VISIBLE : View.GONE);
        }
    }

    @Override
    public void onTabUnselected(TabLayout.Tab tab) {

    }

    @Override
    public void onTabReselected(TabLayout.Tab tab) {

    }
}