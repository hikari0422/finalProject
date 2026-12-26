package com.my.finalproject;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;

public class MainActivity extends Utils implements AdapterView.OnItemSelectedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        new DBHelper(this).getReadableDatabase();

        Spinner tableNumber = findViewById(R.id.tableNumber);
        tableNumber.setOnItemSelectedListener(this);

        findViewById(R.id.startOrder).setOnClickListener(v -> Utils.changePage(this, v));
        findViewById(R.id.history).setOnClickListener(v -> Utils.changePage(this, v));
    }
    public static String SelectTableNumber = "";
    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        SelectTableNumber = adapterView.getItemAtPosition(i).toString();
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }
}