package com.example.tp6.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp6.MainActivity;
import com.example.tp6.R;
import com.example.tp6.ui.InstrumentListActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        LinearLayout cardInstruments = findViewById(R.id.cardInstruments);
        LinearLayout cardCategories = findViewById(R.id.cardCategories);

        cardInstruments.setOnClickListener(v ->
                startActivity(new Intent(this, InstrumentListActivity.class))
        );

        cardCategories.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class))
        );
    }
}