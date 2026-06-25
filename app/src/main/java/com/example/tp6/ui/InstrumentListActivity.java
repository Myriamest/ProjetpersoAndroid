package com.example.tp6.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp6.R;
import com.example.tp6.api.ApiClient;
import com.example.tp6.model.HydraCollection;
import com.example.tp6.model.Instrument;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InstrumentListActivity extends AppCompatActivity {

    private InstrumentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instrument);

        RecyclerView rv = findViewById(R.id.rvInstruments);

        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new InstrumentAdapter();
        rv.setAdapter(adapter);

        setupBottomNav();

        loadInstruments();
    }

    private void setupBottomNav() {

        BottomNavigationView nav =
                findViewById(R.id.bottomNavigation);

        nav.setSelectedItemId(R.id.nav_instruments);

        nav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_instruments) {
                return true;
            }

            if (id == R.id.nav_panier) {

                startActivity(
                        new Intent(
                                InstrumentListActivity.this,
                                PanierActivity.class
                        )
                );

                return true;
            }

            if (id == R.id.nav_emprunts) {

                startActivity(
                        new Intent(
                                InstrumentListActivity.this,
                                MesEmpruntsActivity.class
                        )
                );

                return true;
            }

            if (id == R.id.nav_logout) {

                logout();

                return true;
            }

            return false;
        });
    }

    private void logout() {

        SharedPreferences prefs =
                getSharedPreferences("auth", MODE_PRIVATE);

        prefs.edit().clear().apply();

        Toast.makeText(
                this,
                "Déconnexion réussie",
                Toast.LENGTH_SHORT
        ).show();

        Intent intent =
                new Intent(this, LoginActivity.class);

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);

        finish();
    }

    private void loadInstruments() {

        ApiClient.getApi()
                .getInstrument()
                .enqueue(new Callback<HydraCollection<Instrument>>() {

                    @Override
                    public void onResponse(
                            Call<HydraCollection<Instrument>> call,
                            Response<HydraCollection<Instrument>> response
                    ) {

                        Log.d(
                                "INSTRUMENT_API",
                                "HTTP = " + response.code()
                        );

                        if (response.isSuccessful()
                                && response.body() != null) {

                            Log.d(
                                    "INSTRUMENT_API",
                                    "Nombre instruments = "
                                            + response.body()
                                            .getMember()
                                            .size()
                            );

                            adapter.setItems(
                                    response.body().getMember()
                            );

                        } else {

                            Toast.makeText(
                                    InstrumentListActivity.this,
                                    "Erreur chargement instruments",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<HydraCollection<Instrument>> call,
                            Throwable t
                    ) {

                        Log.e(
                                "INSTRUMENT_API",
                                "ERREUR",
                                t
                        );

                        Toast.makeText(
                                InstrumentListActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}