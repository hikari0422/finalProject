package com.my.finalproject;

import android.content.Intent;
import android.os.Debug;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class Utils extends AppCompatActivity {

    public void changePage(View v) {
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
            Intent p = new Intent(this, page);
            startActivity(p);
        }
    }

    public void addOrder(View v) {

        View r = (View) v.getParent();

        TextView oc = r.findViewById(R.id.orderCount);

        oc.setText(String.valueOf(Integer.parseInt(oc.getText().toString()) + 1));
    }

    public void miunsOrder(View v) {
        View r = (View) v.getParent();
        TextView oc = r.findViewById(R.id.orderCount);
        int c = Integer.parseInt(oc.getText().toString());

        if (c <= 0) {
            oc.setText("0");
        } else {
            oc.setText(String.valueOf(c - 1));
        }
    }
}

