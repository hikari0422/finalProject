package com.my.finalproject;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Cart extends Utils {

    LinearLayout cartItemsContainer;
    TextView cartTableNumber;
    TextView cartTotalPrice;
    Button btnSubmitOrder;
    DBHelper dbHelper;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        dbHelper = new DBHelper(this);

        cartTableNumber = findViewById(R.id.cartTableNumber);
        cartItemsContainer = findViewById(R.id.cartItemsContainer);
        cartTotalPrice = findViewById(R.id.cartTotalPrice);
        btnSubmitOrder = findViewById(R.id.SubmitOrder);

        cartTableNumber.setText("桌號：" + MainActivity.SelectTableNumber);
        getCartItems();
    }

    private void getCartItems() {
        cartItemsContainer.removeAllViews();
        int total = 0;

        if (Utils.orderList.isEmpty()) {
            TextView orderStatus = new TextView(this);
            orderStatus.setText("購物車中沒有商品");
            orderStatus.setTextSize(18f);
            cartItemsContainer.addView(orderStatus);

            btnSubmitOrder.setEnabled(false);
            cartTotalPrice.setText("總金額：0 元");

            return;
        }

        btnSubmitOrder.setEnabled(true);

        for (CartItem item : Utils.orderList) {
            int itemTotalPrice = item.getPrice() * item.getCount();
            total += itemTotalPrice;

            TextView row = new TextView(this);
            row.setText(String.format(Locale.TAIWAN, "%s x%d $%d（共 $%d）", item.getMealName(), item.getCount(), item.getPrice(), itemTotalPrice));
            row.setTextSize(18f);
            row.setPadding(0, 12, 0, 12);
            cartItemsContainer.addView(row);
        }

        cartTotalPrice.setText("總金額：" + String.valueOf(total) + " 元");
    }

    public void submitOrder(View v) {
        if (Utils.orderList.isEmpty()) {
            Toast.makeText(this, "購物車中沒有商品", Toast.LENGTH_SHORT).show();
            return;
        }

        int tableNumber = Integer.parseInt(MainActivity.SelectTableNumber);
        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.TAIWAN).format(new Date());
        String time = new SimpleDateFormat("HH:mm:ss", Locale.TAIWAN).format(new Date());

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();

        try {
            int orderNumber = generateOrderNumber(db);

            for (CartItem item : Utils.orderList) {
                ContentValues values = new ContentValues();
                values.put("order_number", orderNumber);
                values.put("date", date);
                values.put("time", time);
                values.put("meal_name", item.getMealName());
                values.put("price", item.getPrice());
                values.put("table_number", tableNumber);
                values.put("count", item.getCount());
                db.insertOrThrow("orders", null, values);
            }

//            db.setTransactionSuccessful();
//            Utils.orderList.clear();
//
//            Toast.makeText(this, "訂單已送出（單號 #" + orderNumber + "）", Toast.LENGTH_LONG).show();
//            getCartItems();
//            finish();

            db.setTransactionSuccessful();
            Utils.orderList.clear();

            Toast.makeText(this, "訂單已送出（單號 #" + orderNumber + "）", Toast.LENGTH_LONG).show();

            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();

        } catch (Exception e) {
            Toast.makeText(this, "error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        } finally {
            db.endTransaction();
        }
    }

    private int generateOrderNumber(SQLiteDatabase db) {
        int maxOrderNumber = 0;

        try (Cursor c = db.rawQuery("SELECT MAX(order_number) FROM orders", null)) {
            if (c.moveToFirst() && !c.isNull(0)) {
                maxOrderNumber = c.getInt(0);
            }
            return maxOrderNumber + 1;
        }
    }

}
