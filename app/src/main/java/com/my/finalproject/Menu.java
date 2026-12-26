package com.my.finalproject;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabLayout;

public class Menu extends AppCompatActivity implements TabLayout.OnTabSelectedListener {
    View[] pages;
    TextView menuTableNumber;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        menuTableNumber = findViewById(R.id.menuTableNumber);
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

        menuTableNumber.setText("桌號：" + MainActivity.SelectTableNumber);

        findViewById(R.id.cart_btn).setOnClickListener(v -> Utils.changePage(this, v));

        for (View page : pages) {
            bindButtons(page);
        }
    }

    private void bindButtons(View v) {
        if (v instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) v;
            for (int i = 0; i < group.getChildCount(); i++) {
                bindButtons(group.getChildAt(i));
            }
        } else if (v.getId() == R.id.btn_add) {
            v.setOnClickListener(Utils::addOrder);
        } else if (v.getId() == R.id.btn_minus) {
            v.setOnClickListener(Utils::miunsOrder);
        }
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