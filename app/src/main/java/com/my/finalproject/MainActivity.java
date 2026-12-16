package com.my.finalproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void changePage(View v) {
        Class<?> page = null;

        switch (v.getId()) {
            case R.id.startOrder:
                page = Menu.class;
        }

        if (page != null) {
            Intent p = new Intent(this, page);
            startActivity(p);
        }
    }

}