package com.my.finalproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Cart extends Utils {

    LinearLayout cartItemsContainer;
    TextView cartTableNumber;
    TextView cartTotalPrice;
    Button btnSubmitOrder;
    DBHelper dbHelper;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartTableNumber = findViewById(R.id.cartTableNumber);
        cartTableNumber.setText("桌號：" + MainActivity.SelectTableNumber);
    }

}
