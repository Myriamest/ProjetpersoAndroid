package com.example.tp6.ui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp6.R;
import com.example.tp6.api.ApiClient;
import com.example.tp6.model.Categorie;
import com.example.tp6.model.CategorieCreateRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.text.Normalizer;

public class CreateCategorieActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etDescription;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_categories);

        etName = findViewById(R.id.etName);
        etDescription = findViewById(R.id.etDescription);

        Button btnBack = findViewById(R.id.btnBack);
        Button btnCreate = findViewById(R.id.btnCreate);

        btnBack.setOnClickListener(v -> finish());
        btnCreate.setOnClickListener(v -> createProduct());
    }

    private void createProduct() {
        String name = etName.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError("Nom obligatoire");
            return;
        }


        CategorieCreateRequest request = new CategorieCreateRequest(
                name, description
        );

        ApiClient.getApi().createCategorie(request).enqueue(new Callback<Categorie>() {
            @Override
            public void onResponse(Call<Categorie> call, Response<Categorie> response) {
                if (response.isSuccessful()) {
                    finish();
                }
            }

            @Override
            public void onFailure(Call<Categorie> call, Throwable t) {
                t.printStackTrace();
            }
        });
    }

    private String slugify(String input) {
        String s = input.toLowerCase().trim();
        s = Normalizer.normalize(s, Normalizer.Form.NFD);
        s = s.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        s = s.replaceAll("[^a-z0-9]+", "-");
        s = s.replaceAll("(^-|-$)", "");
        return s.isEmpty() ? "n-a" : s;
    }
}
