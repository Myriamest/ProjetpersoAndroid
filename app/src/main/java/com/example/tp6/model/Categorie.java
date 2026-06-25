package com.example.tp6.model;

import com.google.gson.annotations.SerializedName;

public class Categorie {

    private int id;
    @SerializedName("nomCategorie")
    private String name;
    private String description;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }


    public String getDescription() {
        return description;
    }

}
