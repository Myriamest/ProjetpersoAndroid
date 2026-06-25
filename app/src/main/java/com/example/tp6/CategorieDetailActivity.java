package com.example.tp6;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tp6.api.ApiClient;
import com.example.tp6.model.Categorie;
import com.example.tp6.model.CategorieCreateRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.text.Normalizer;

public class CategorieDetailActivity extends AppCompatActivity {

    private EditText etName, etDescription;
    private TextView tvResult;
    private int CategorieId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories_detail);

        // Gestion des insets (EdgeToEdge)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.etName), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialisation des views
        etName = findViewById(R.id.etName);
        etDescription = findViewById(R.id.etDescription);
        tvResult = findViewById(R.id.tvResult);

        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());


        // Récupération de l'ID categorie
        CategorieId = getIntent().getIntExtra("Categorie_id", -1);
        if (CategorieId == -1) {
            tvResult.setText("Erreur : categorie non trouvé");
            return;
        }

        // Charger la categorie
        loadCategorie(CategorieId);

        // Supprimer le produit
        btnDelete.setOnClickListener(v -> confirmDelete());
    }

    private void loadCategorie(int id) {
        ApiClient.getApi().getCategorieById(id).enqueue(new Callback<Categorie>() {
            @Override
            public void onResponse(Call<Categorie> call, Response<Categorie> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    tvResult.setText("Erreur chargement (HTTP " + response.code() + ")");
                    return;
                }

                Categorie p = response.body();
                etName.setText(p.getName());
                etDescription.setText(p.getDescription());





                tvResult.setText("categorie chargé");
            }

            @Override
            public void onFailure(Call<Categorie> call, Throwable t) {
                tvResult.setText("Erreur réseau");
            }
        });
    }

    private void updateProduct() {
        String name = etName.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        CategorieCreateRequest req = new CategorieCreateRequest(
                name,description
        );

        ApiClient.getApi().updateCategorie(CategorieId, req).enqueue(new Callback<Categorie>() {
            @Override
            public void onResponse(Call<Categorie> call, Response<Categorie> response) {
                if (!response.isSuccessful()) {
                    tvResult.setText("HTTP " + response.code());
                    return;
                }
                tvResult.setText("Categorie modifié");
            }

            @Override
            public void onFailure(Call<Categorie> call, Throwable t) {
                tvResult.setText("Erreur réseau");
            }
        });
    }

    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Supprimer la categorie")
                .setMessage("Êtes-vous sûr de vouloir supprimer cette categorie ?")
                .setPositiveButton("Oui, supprimer", (dialog, which) -> deleteCategorie())
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void deleteCategorie() {
        tvResult.setText("Suppression...");
        ApiClient.getApi().deleteCategorie(CategorieId).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (!response.isSuccessful()) {
                    tvResult.setText("Erreur delete HTTP " + response.code());
                    return;
                }
                tvResult.setText("Produit supprimé");
                finish();
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                tvResult.setText("Erreur réseau: " + t.getMessage());
            }
        });
    }


    public boolean onSupportNavigateUp()
    {
        finish();
        return true;
    }

}
