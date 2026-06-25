package com.example.tp6.model;

import java.util.List;

public class PanierRequest {

    private List<Integer> ids;
    private int user_id;

    public PanierRequest(List<Integer> ids, int user_id) {
        this.ids = ids;
        this.user_id = user_id;
    }
}