package com.example.tp6.cart;

import com.example.tp6.model.Instrument;
import java.util.ArrayList;
import java.util.List;

public class CartManager {

    private static CartManager instance;
    private final List<Instrument> cartItems = new ArrayList<>();

    private CartManager() {}

    public static CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addToCart(Instrument instrument) {
        cartItems.add(instrument);
    }

    public void removeFromCart(Instrument instrument) {
        cartItems.remove(instrument);
    }

    public List<Instrument> getCartItems() {
        return cartItems;
    }

    public void clearCart() {
        cartItems.clear();
    }

    public int getCount() {
        return cartItems.size();
    }
}
