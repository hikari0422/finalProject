package com.my.finalproject;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;

public class MainActivity extends Utils implements AdapterView.OnItemSelectedListener {

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        db = new DBHelper(this);
        db.getReadableDatabase();

        setContentView(R.layout.activity_main);
        Spinner tableNumber = findViewById(R.id.tableNumber);
        tableNumber.setOnItemSelectedListener(this);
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