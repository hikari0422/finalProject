package com.my.finalproject;

public class CartItem {
    private int orderNumber;
    private String date;
    private String time;
    private String mealName;
    private int price;
    private int tableNumber;
    private int count;

//    public CartItem() {}
    public CartItem(int orderNumber, String date, String time, String mealName, int price, int tableNumber, int count){
        this.orderNumber = orderNumber;
        this.date = date;
        this.time = time;
        this.mealName = mealName;
        this.price = price;
        this.tableNumber = tableNumber;
        this.count = count;
    }

//    public int getOrderNumber() {
//        return orderNumber;
//    }
//
//    public String getDate() {
//        return date;
//    }
//
//    public String getTime() {
//        return time;
//    }

    public String getMealName() {
        return mealName;
    }

    public int getPrice() {
        return price;
    }

//    public int getTableNumber() {
//        return tableNumber;
//    }

    public int getCount() {
        return count;
    }

    public void setCount(int num) {
        this.count = num;
    }
}
