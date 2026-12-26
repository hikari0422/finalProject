package com.my.finalproject;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Utils extends AppCompatActivity {

    public static void changePage(Context c, View v) {
        Class<?> page = null;

        switch (v.getId()) {
            case R.id.startOrder:
                page = Menu.class;
                break;
            case R.id.cart_btn:
                page = Cart.class;
                break;
            case R.id.history:
                page = History.class;
                break;
        }

        if (page != null) {
            Intent p = new Intent(c, page);
            c.startActivity(p);
        }
    }

    public static ArrayList<CartItem> orderList = new ArrayList<>();

    public static void addOrder(View v) {
        View r = (View) v.getParent();

        TextView oc = r.findViewById(R.id.orderCount);
        TextView tvName = r.findViewById(R.id.meal_name);
        TextView tvPrice = r.findViewById(R.id.price);

        String mealName = tvName.getText().toString();
        int price = Integer.parseInt(tvPrice.getText().toString());
        int orderCount = Integer.parseInt(oc.getText().toString()) + 1;

        oc.setText(String.valueOf(orderCount));

        for (CartItem i : orderList) {
            if (i.getMealName().equals(mealName)) {
                i.setCount(orderCount);
                return;
            }
        }

        orderList.add(new CartItem(0, "", "", mealName, price, 0, orderCount));
    }

    public static void miunsOrder(View v) {
        View r = (View) v.getParent();
        TextView oc = r.findViewById(R.id.orderCount);
        TextView tvName = r.findViewById(R.id.meal_name);

        int c = Integer.parseInt(oc.getText().toString());

        if (c <= 0) {
            oc.setText("0");
            return;
        }

        int newCount = c - 1;
        String name = tvName.getText().toString();

        oc.setText(String.valueOf(newCount));

        for (int i = 0; i < orderList.size(); i++) {
            CartItem item = orderList.get(i);

            if (item.getMealName().equals(name)) {
                if (newCount <= 0) {
                    orderList.remove(i);
                } else {
                    item.setCount(newCount);
                }
                return;
            }
        }
    }
}

