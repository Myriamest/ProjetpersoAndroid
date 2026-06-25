package com.example.tp6.cart;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class PanierManager {

    private static final String PREF_NAME = "cart_prefs";
    private static final String KEY_CART = "cart_ids";

    public static void add(Context context, int id) {
        Set<String> cart = getCart(context);
        cart.add(String.valueOf(id));
        save(context, cart);
    }

    public static void remove(Context context, int id) {
        Set<String> cart = getCart(context);
        cart.remove(String.valueOf(id));
        save(context, cart);
    }

    public static Set<String> getCart(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return new HashSet<>(prefs.getStringSet(KEY_CART, new HashSet<>()));
    }

    public static void clear(Context context) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .remove(KEY_CART)
                .apply();
    }

    private static void save(Context context, Set<String> cart) {
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .putStringSet(KEY_CART, cart)
                .apply();
    }
}