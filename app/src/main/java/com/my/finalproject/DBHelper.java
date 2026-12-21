package com.my.finalproject;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "order.db";
    private static final int DB_VERSION = 1;

    public DBHelper (Context c) {
        super(c, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(
                "CREATE TABLE orders (" +
                        //"id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "order_number INTEGER NOT NULL, " +
                        "date TEXT NOT NULL, " +
                        "time TEXT NOT NULL," +
                        "meal_name TEXT NOT NULL, " +
                        "price INTEGER NOT NULL, " +
                        "table_number INTEGER NOT NULL, " +
                        "count INTEGER NOT NULL" +
                        ")"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }
}
