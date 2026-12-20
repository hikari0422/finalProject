package com.my.finalproject;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;

public class Menu extends Utils implements TabLayout.OnTabSelectedListener {
    private DBHelper dbhelper;
    private SQLiteDatabase sqlitedb;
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

        dbhelper = new DBHelper(this);
        sqlitedb = dbhelper.getWritableDatabase();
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