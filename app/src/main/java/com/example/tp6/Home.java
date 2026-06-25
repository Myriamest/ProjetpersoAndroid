package com.example.tp6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp6.ui.CreateCategorieActivity;

public class Home extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Button btnGoMain = findViewById(R.id.btnGoMain);
        btnGoMain.setOnClickListener(v -> {
            Intent i = new Intent(Home.this, MainActivity.class);
            startActivity(i);
        });

        Button btnGoCreate = findViewById(R.id.btnGoCreate);
        btnGoCreate.setOnClickListener(v -> {
            Intent i = new Intent(Home.this, CreateCategorieActivity.class);
            startActivity(i);
        });
    }
}