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
import com.example.tp6.model.Instrument;
import com.example.tp6.model.InstrumentCreateRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InstrumentDetailActivity extends AppCompatActivity {

    private EditText etName;
    private TextView tvResult;
    private int instrumentId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instrument_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.etName), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etName = findViewById(R.id.etName);
        tvResult = findViewById(R.id.tvResult);
        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnUpdate = findViewById(R.id.btnUpdate);

        instrumentId = getIntent().getIntExtra("Instrument_id", -1);
        if (instrumentId == -1) {
            tvResult.setText("Erreur : instrument non trouvé");
            return;
        }

        loadInstrument(instrumentId);

        btnDelete.setOnClickListener(v -> confirmDelete());
        btnUpdate.setOnClickListener(v -> updateInstrument());
    }

    private void loadInstrument(int id) {
        ApiClient.getApi().getInstrumentById(id).enqueue(new Callback<Instrument>() {

            @Override
            public void onResponse(Call<Instrument> call, Response<Instrument> response) {
                if (!response.isSuccessful() || response.body() == null) {
                    tvResult.setText("Erreur chargement (HTTP " + response.code() + ")");
                    return;
                }

                Instrument instrument = response.body();
                etName.setText(instrument.getName());
                tvResult.setText("Instrument chargé");
            }

            @Override
            public void onFailure(Call<Instrument> call, Throwable t) {
                tvResult.setText("Erreur réseau : " + t.getMessage());
            }
        });
    }

    private void updateInstrument() {
        String name = etName.getText().toString().trim();

        if (name.isEmpty()) {
            tvResult.setText("Le nom est obligatoire");
            return;
        }

        InstrumentCreateRequest req = new InstrumentCreateRequest(name);

        ApiClient.getApi().updateInstrument(instrumentId, req).enqueue(new Callback<Instrument>() {
            @Override
            public void onResponse(Call<Instrument> call, Response<Instrument> response) {
                if (!response.isSuccessful()) {
                    tvResult.setText("Erreur HTTP " + response.code());
                    return;
                }

                tvResult.setText("Instrument modifié");
            }

            @Override
            public void onFailure(Call<Instrument> call, Throwable t) {
                tvResult.setText("Erreur réseau : " + t.getMessage());
            }
        });
    }

    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Supprimer l'instrument")
                .setMessage("Êtes-vous sûr de vouloir supprimer cet instrument ?")
                .setPositiveButton("Oui, supprimer", (dialog, which) -> deleteInstrument())
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void deleteInstrument() {
        tvResult.setText("Suppression...");

        ApiClient.getApi().deleteInstrument(instrumentId).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (!response.isSuccessful()) {
                    tvResult.setText("Erreur delete HTTP " + response.code());
                    return;
                }

                tvResult.setText("Instrument supprimé");
                finish();
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                tvResult.setText("Erreur réseau : " + t.getMessage());
            }
        });
    }


    public boolean onSupportNavigateUp()
    {
        finish();
        return true;
    }

}