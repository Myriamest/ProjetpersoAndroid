package com.example.tp6.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp6.R;
import com.example.tp6.api.ApiClient;
import com.example.tp6.model.Emprunt;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MesEmpruntsActivity extends AppCompatActivity {

    private static final String TAG = "EMPRUNTS";

    private RecyclerView rv;
    private EmpruntAdapter adapter;

    private TextView tvQuota;
    private TextView tvUsed;
    private TextView tvAbonnement;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mes_emprunts);

        initViews();
        initRecycler();
        setupBottomNav();

        loadSessionInfo();
        loadEmprunts();
    }

    private void initViews() {
        rv = findViewById(R.id.rvEmprunts);

        tvQuota = findViewById(R.id.tvQuota);
        tvUsed = findViewById(R.id.tvUsed);
        tvAbonnement = findViewById(R.id.tvAbonnement);
    }

    private void initRecycler() {
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new EmpruntAdapter();
        rv.setAdapter(adapter);
    }

    private SharedPreferences prefs() {
        return getSharedPreferences("auth", MODE_PRIVATE);
    }

    private int getUserId() {
        return prefs().getInt("user_id", -1);
    }

    private void loadSessionInfo() {

        SharedPreferences prefs = prefs();

        int quota = prefs.getInt("quota", 0);
        int used = prefs.getInt("used", 0);
        String abonnement = prefs.getString("abonnement", "NON DÉFINI");

        tvQuota.setText("Quota : " + quota);
        tvUsed.setText("Utilisé : " + used);
        tvAbonnement.setText("Abonnement : " + abonnement);

        Log.d(TAG, "SESSION => abonnement=" + abonnement +
                " quota=" + quota +
                " used=" + used);
    }

    private void loadEmprunts() {

        int userId = getUserId();

        Log.d(TAG, "userId = " + userId);

        if (userId <= 0) {
            Toast.makeText(this,
                    "Session expirée",
                    Toast.LENGTH_LONG).show();

            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        ApiClient.getApi()
                .getMesEmprunts(userId)
                .enqueue(new Callback<List<Emprunt>>() {

                    @Override
                    public void onResponse(Call<List<Emprunt>> call,
                                           Response<List<Emprunt>> response) {

                        Log.d(TAG, "HTTP = " + response.code());

                        if (response.isSuccessful() && response.body() != null) {

                            adapter.setItems(response.body());

                        } else {

                            try {
                                Log.e(TAG, "ERROR BODY = " +
                                        (response.errorBody() != null
                                                ? response.errorBody().string()
                                                : "null"));
                            } catch (Exception ignored) {}

                            Toast.makeText(MesEmpruntsActivity.this,
                                    "Erreur chargement emprunts",
                                    Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<List<Emprunt>> call,
                                          Throwable t) {

                        Log.e(TAG, "NETWORK ERROR", t);

                        Toast.makeText(MesEmpruntsActivity.this,
                                "Erreur réseau",
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void setupBottomNav() {

        BottomNavigationView nav = findViewById(R.id.bottomNavigation);
        nav.setSelectedItemId(R.id.nav_emprunts);

        nav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_instruments) {
                startActivity(new Intent(this, InstrumentListActivity.class));
                finish();
                return true;
            }

            if (id == R.id.nav_panier) {
                startActivity(new Intent(this, PanierActivity.class));
                finish();
                return true;
            }

            if (id == R.id.nav_logout) {

                prefs().edit().clear().apply();

                startActivity(new Intent(this, LoginActivity.class));
                finishAffinity();

                return true;
            }

            return id == R.id.nav_emprunts;
        });
    }
}