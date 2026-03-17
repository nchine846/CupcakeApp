package com.example.cupcakeapp.model;

import androidx.lifecycle.ViewModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class OrderViewModel extends ViewModel {

    private int quantity = 0;
    private String flavor = "";
    private String date = "";
    private double price = 0;

    private final double PRICE_PER_CUPCAKE = 2.0;
    private final double SAME_DAY_SURCHARGE = 3.0;

    // ===== SET =====
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        updatePrice();
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public void setDate(String date) {
        this.date = date;
        updatePrice();
    }

    // ===== GET =====
    public int getQuantity() {
        return quantity;
    }

    public String getFlavor() {
        return flavor;
    }

    public String getDate() {
        return date;
    }

    public double getPrice() {
        return price;
    }

    // ===== LOGIC GIÁ =====
    private void updatePrice() {
        price = quantity * PRICE_PER_CUPCAKE;

        if (date.equals(getPickupOptions().get(0))) {
            price += SAME_DAY_SURCHARGE;
        }
    }

    // ===== DANH SÁCH NGÀY =====
    public List<String> getPickupOptions() {
        List<String> list = new ArrayList<>();

        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat format = new SimpleDateFormat("EEE MMM d", Locale.getDefault());

        for (int i = 0; i < 7; i++) {
            list.add(format.format(calendar.getTime()));
            calendar.add(Calendar.DATE, 1);
        }

        return list;
    }

    // ===== RESET =====
    public void resetOrder() {
        quantity = 0;
        flavor = "";
        date = "";
        price = 0;
    }
}