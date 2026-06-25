package com.example.tp6.model;

import java.util.List;

public class Emprunt {

    private int id;
    private String status;
    private String dateEmprunt;
    private String dateRetourPrevue;
    private Integer penalite;
    private List<InstrumentMini> instruments;

    public int getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getDateEmprunt() {
        return dateEmprunt;
    }

    public String getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public Integer getPenalite() {
        return penalite;
    }

    public List<InstrumentMini> getInstruments() {
        return instruments;
    }
}