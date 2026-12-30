package com.my.finalproject;

import android.app.DatePickerDialog;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class History extends AppCompatActivity {

    private LinearLayout historyContainer;
    private DBHelper dbHelper;

    TextView dateRange;
    TextView sellData;
    TextView sellDataDetail;
//---------------------------------------------------------------------------------

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        historyContainer = findViewById(R.id.historyContainer);
        dbHelper = new DBHelper(this);
        dateRange = findViewById(R.id.dateRange);
        sellData = findViewById(R.id.date_data);
        sellDataDetail = findViewById(R.id.dataDetail);

        loadHistoryOrders(null, null);
    }
//---------------------------------------------------------------------------------


    private void loadHistoryOrders(String startDate, String endDate) {
        historyContainer.removeAllViews();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Map<Integer, StringBuilder> orderBlocks = new LinkedHashMap<>();
        Map<Integer, Integer> orderTotals = new LinkedHashMap<>();

        int grandTotal = 0;
        int orderCount = 0;

        String sql;
        String[] args;

        String mealSql;
        String[] mealArgs;
//---------------------------------------------------------------------------------

        if (startDate != null && endDate != null) {
            sql = "SELECT order_number, date, time, meal_name, price, table_number, count " +
                    "FROM orders WHERE date BETWEEN ? AND ? ORDER BY order_number DESC";
            args = new String[]{startDate, endDate};

            mealSql = "SELECT meal_name, SUM(count) AS total_count " +
                    "FROM orders WHERE date BETWEEN ? AND ? " +
                    "GROUP BY meal_name ORDER BY total_count DESC";
            mealArgs = new String[]{startDate, endDate};
        } else {
            sql = "SELECT order_number, date, time, meal_name, price, table_number, count " +
                    "FROM orders ORDER BY order_number DESC";
            args = null;

            mealSql = "SELECT meal_name, SUM(count) AS total_count " +
                    "FROM orders GROUP BY meal_name ORDER BY total_count DESC";
            mealArgs = null;
        }
//---------------------------------------------------------------------------------

        try (Cursor c = db.rawQuery(sql, args)) {

            while (c.moveToNext()) {

                int orderNumber = c.getInt(c.getColumnIndexOrThrow("order_number"));
                String date = c.getString(c.getColumnIndexOrThrow("date"));
                String time = c.getString(c.getColumnIndexOrThrow("time"));
                String mealName = c.getString(c.getColumnIndexOrThrow("meal_name"));
                int price = c.getInt(c.getColumnIndexOrThrow("price"));
                int tableNumber = c.getInt(c.getColumnIndexOrThrow("table_number"));
                int count = c.getInt(c.getColumnIndexOrThrow("count"));
//---------------------------------------------------------------------------------

                int subtotal = price * count;

                if (!orderBlocks.containsKey(orderNumber)) {

                    orderCount++;

                    StringBuilder sb = new StringBuilder();

                    sb.append(String.format(
                            Locale.TAIWAN,
                            "單號 #%d｜桌號：%d｜%s %s\n",
                            orderNumber, tableNumber, date, time
                    ));

                    orderBlocks.put(orderNumber, sb);
                    orderTotals.put(orderNumber, 0);
                }
//---------------------------------------------------------------------------------
                orderBlocks.get(orderNumber).append(String.format(
                        Locale.TAIWAN,
                        "  - %s x%d（$%d）",
                        mealName, count, subtotal
                )).append("\n");
//---------------------------------------------------------------------------------

                orderTotals.put(
                        orderNumber,
                        orderTotals.get(orderNumber) + subtotal
                );
//---------------------------------------------------------------------------------

                grandTotal += subtotal;
            }
        }
//---------------------------------------------------------------------------------

        sellData.setText("營業額：$" + grandTotal + " 共 " + orderCount + " 單\n" + "▼ 商品銷售數量");
//---------------------------------------------------------------------------------

        StringBuilder detail = new StringBuilder();

        try (Cursor mc = db.rawQuery(mealSql, mealArgs)) {
            while (mc.moveToNext()) {
                detail.append(mc.getString(0))
                        .append("：")
                        .append(mc.getInt(1))
                        .append(" 份\n");
            }
        }

        sellDataDetail.setText(detail.toString());
        sellDataDetail.setVisibility(View.GONE);
//---------------------------------------------------------------------------------

        if (orderBlocks.isEmpty()) {

            TextView emptyView = new TextView(this);
            emptyView.setText("該日期區間沒有歷史訂單");
            emptyView.setTextSize(18f);

            historyContainer.addView(emptyView);
            return;
        }
//---------------------------------------------------------------------------------

        for (Map.Entry<Integer, StringBuilder> entry : orderBlocks.entrySet()) {

            int orderNumber = entry.getKey();

            String text = entry.getValue().toString() + "總計：$" + orderTotals.get(orderNumber);

            TextView card = new TextView(this);

            card.setText(text);
            card.setTextSize(17f);
            card.setPadding(24, 20, 24, 20);
            card.setBackgroundColor(0x11000000);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );

            params.setMargins(0, 0, 0, 24);

            card.setLayoutParams(params);

            historyContainer.addView(card);
        }
    }
//---------------------------------------------------------------------------------

    public void displayFoodCount(View v) {
        if (sellDataDetail.getVisibility() == View.GONE) {
            sellDataDetail.setVisibility(View.VISIBLE);
            sellData.setText(sellData.getText().toString().replace("▼", "▲"));
        } else {
            sellDataDetail.setVisibility(View.GONE);
            sellData.setText(sellData.getText().toString().replace("▲", "▼"));
        }
    }
//---------------------------------------------------------------------------------

    public void getDateRange(View v) {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.TAIWAN);

        String endDate = sdf.format(cal.getTime());

        if (v.getId() == R.id.allHistory) {
            loadHistoryOrders(null, null);
            dateRange.setText("");
        } else {
            switch (v.getId()) {
                case R.id.todayHistory:
                    break;
                case R.id.weekHistory:
                    cal.add(Calendar.DAY_OF_MONTH, -6);
                    break;
                case R.id.monthHistory:
                    cal.add(Calendar.MONTH, -1);
                    break;
                case R.id.yearHistory:
                    cal.add(Calendar.YEAR, -1);
                    break;
            }

            String startDate = sdf.format(cal.getTime());
            loadHistoryOrders(startDate, endDate);
            dateRange.setText(startDate + " ~ " + endDate);
        }
    }
//---------------------------------------------------------------------------------

    public void getCustomDateRange(View v) {
        Calendar cal = Calendar.getInstance();

        new DatePickerDialog(this, (view, y, m, d) -> {
            String startDate = String.format(Locale.TAIWAN, "%04d-%02d-%02d", y, m + 1, d);

            new DatePickerDialog(this, (view2, y2, m2, d2) -> {
                String endDate = String.format(Locale.TAIWAN, "%04d-%02d-%02d", y2, m2 + 1, d2);

                if (startDate.compareTo(endDate) > 0) {
                    Toast.makeText(this, "開始日期不能晚於結束日期", Toast.LENGTH_LONG).show();
                    return;
                }

                loadHistoryOrders(startDate, endDate);
                dateRange.setText(startDate + " ~ " + endDate);
            }, y, m, d).show();
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }
}
