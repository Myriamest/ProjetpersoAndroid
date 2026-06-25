package com.example.tp6.model;

import com.google.gson.annotations.SerializedName;

public class Instrument {

    private int id;

    @SerializedName("nom")
    private String name;

    private String description;
    private String image;

    private boolean disponible;   // AJOUT ICI

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getImage() {
        return image;
    }

    public boolean isDisponible() {
        return disponible;
    }
}