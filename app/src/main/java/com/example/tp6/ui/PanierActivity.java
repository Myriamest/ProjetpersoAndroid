package com.example.tp6.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp6.R;
import com.example.tp6.api.ApiClient;
import com.example.tp6.cart.PanierManager;
import com.example.tp6.model.HydraCollection;
import com.example.tp6.model.Instrument;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PanierActivity extends AppCompatActivity {

    private TextView tvTitle, tvCount, tvEmpty, tvQuotaInfo;
    private RecyclerView rvPanier;

    private InstrumentPanierAdapter adapter;

    private Button btnVider, btnValider;

    private int quota;
    private int used;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_panier);

        tvTitle = findViewById(R.id.tvTitle);
        tvCount = findViewById(R.id.tvCount);
        tvEmpty = findViewById(R.id.tvEmpty);

        rvPanier = findViewById(R.id.rvPanier);
        rvPanier.setLayoutManager(new LinearLayoutManager(this));

        adapter = new InstrumentPanierAdapter();
        rvPanier.setAdapter(adapter);

        btnVider = findViewById(R.id.btnVider);
        btnValider = findViewById(R.id.btnValider);

        loadUserData();

        btnVider.setOnClickListener(v -> {
            PanierManager.clear(this);
            Toast.makeText(this, "Panier vidé", Toast.LENGTH_SHORT).show();
            loadPanier();
        });

        btnValider.setOnClickListener(v -> validatePanier());

        setupBottomNav();
        loadPanier();
    }

    private void loadUserData() {
        SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);

        quota = prefs.getInt("quota", 0);
        used = prefs.getInt("used", 0);

        updateQuotaButton();
    }

    private void updateQuotaButton() {
        if (used >= quota) {
            btnValider.setEnabled(false);
            btnValider.setText("Quota atteint");
        } else {
            btnValider.setEnabled(true);
            btnValider.setText("Valider l'emprunt");
        }
    }

    private void loadPanier() {

        Set<String> idsSet = PanierManager.getCart(this);
        List<String> ids = new ArrayList<>(idsSet);

        tvCount.setText(ids.size() + " article(s)");

        if (ids.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvPanier.setVisibility(View.GONE);
            return;
        }

        tvEmpty.setVisibility(View.GONE);
        rvPanier.setVisibility(View.VISIBLE);

        ApiClient.getApi()
                .getInstrument()
                .enqueue(new Callback<HydraCollection<Instrument>>() {

                    @Override
                    public void onResponse(Call<HydraCollection<Instrument>> call,
                                           Response<HydraCollection<Instrument>> response) {

                        if (response.isSuccessful() && response.body() != null) {

                            List<Instrument> all = response.body().getMember();
                            List<Instrument> panierItems = new ArrayList<>();

                            for (Instrument i : all) {
                                if (ids.contains(String.valueOf(i.getId()))) {
                                    panierItems.add(i);
                                }
                            }

                            adapter.setItems(panierItems);
                        }
                    }

                    @Override
                    public void onFailure(Call<HydraCollection<Instrument>> call, Throwable t) {
                        Toast.makeText(PanierActivity.this,
                                "Erreur chargement panier",
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void validatePanier() {

        Set<String> ids = PanierManager.getCart(this);

        if (ids.isEmpty()) {
            Toast.makeText(this, "Panier vide", Toast.LENGTH_SHORT).show();
            return;
        }

        if (used >= quota) {
            Toast.makeText(this,
                    "Quota dépassé, impossible de valider",
                    Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this,
                "À connecter à /panier/valider Symfony",
                Toast.LENGTH_SHORT).show();

        // TODO: appel API validation ici si tu veux
    }

    private void setupBottomNav() {

        BottomNavigationView nav = findViewById(R.id.bottomNavigation);
        nav.setSelectedItemId(R.id.nav_panier);

        nav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_instruments) {
                startActivity(new Intent(this, InstrumentListActivity.class));
                finish();
                return true;
            }

            if (id == R.id.nav_emprunts) {
                startActivity(new Intent(this, MesEmpruntsActivity.class));
                finish();
                return true;
            }

            if (id == R.id.nav_logout) {
                SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);
                prefs.edit().clear().apply();

                startActivity(new Intent(this, LoginActivity.class));
                finish();
                return true;
            }

            return id == R.id.nav_panier;
        });
    }
}