package com.example.tp6.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HydraCollection<T> {

    @SerializedName("member")
    private List<T> member;

    @SerializedName("totalItems")
    private int totalItems;

    public List<T> getMember() {
        return member;
    }

    public int getTotalItems() {
        return totalItems;
    }
}