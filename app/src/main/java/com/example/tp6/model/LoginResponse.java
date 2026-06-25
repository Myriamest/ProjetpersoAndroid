package com.example.tp6.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class LoginResponse {

    private String message;

    @SerializedName("user_id")
    private int userId;

    private List<String> roles;

    private int quota;

    private String abonnement;

    private int used;

    public String getMessage() { return message; }
    public int getUserId() { return userId; }
    public List<String> getRoles() { return roles; }

    public int getQuota() { return quota; }
    public String getAbonnement() { return abonnement; }
    public int getUsed() { return used; }
}