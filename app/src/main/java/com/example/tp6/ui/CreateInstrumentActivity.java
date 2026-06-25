package com.example.tp6.ui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp6.R;
import com.example.tp6.api.ApiClient;
import com.example.tp6.model.Instrument;
import com.example.tp6.model.InstrumentCreateRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CreateInstrumentActivity extends AppCompatActivity {

    private EditText etName;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_instrument);

        etName = findViewById(R.id.etName);

        Button btnBack = findViewById(R.id.btnBack);
        Button btnCreate = findViewById(R.id.btnCreate);

        btnBack.setOnClickListener(v -> finish());
        btnCreate.setOnClickListener(v -> createInstrument());
    }

    private void createInstrument() {
        String name = etName.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError("Nom obligatoire");
            return;
        }

        InstrumentCreateRequest request = new InstrumentCreateRequest(name);

        ApiClient.getApi().createInstrument(request).enqueue(new Callback<Instrument>() {
            @Override
            public void onResponse(Call<Instrument> call, Response<Instrument> response) {
                if (response.isSuccessful()) {
                    finish();
                }
            }

            @Override
            public void onFailure(Call<Instrument> call, Throwable t) {
                t.printStackTrace();
            }
        });
    }
}