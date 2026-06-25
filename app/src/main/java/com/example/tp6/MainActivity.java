package com.example.tp6;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tp6.api.ApiClient;
import com.example.tp6.model.HydraCollection;
import com.example.tp6.model.Instrument;
import com.example.tp6.ui.CreateCategorieActivity;
import com.example.tp6.ui.InstrumentAdapter;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private InstrumentAdapter adapter;
    private RecyclerView rv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        rv = findViewById(R.id.rvCategories); // tu peux renommer plus tard
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new InstrumentAdapter();
        rv.setAdapter(adapter);

        Button btnGoCreate = findViewById(R.id.btnGoCreate);
        btnGoCreate.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, CreateCategorieActivity.class);
            startActivity(i);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadInstruments();
    }

    private void loadInstruments() {

        ApiClient.getApi().getInstrument().enqueue(new Callback<HydraCollection<Instrument>>() {

            @Override
            public void onResponse(Call<HydraCollection<Instrument>> call,
                                   Response<HydraCollection<Instrument>> response) {

                Log.d("INSTRUMENT", "code = " + response.code());

                if (!response.isSuccessful()) {
                    try {
                        Log.e("INSTRUMENT", "errorBody = " + response.errorBody().string());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return;
                }

                if (response.body() == null) {
                    Log.e("INSTRUMENT", "body is NULL");
                    return;
                }

                adapter.setItems(response.body().getMember());
            }
            @Override
            public void onFailure(Call<HydraCollection<Instrument>> call, Throwable t) {

                Toast.makeText(MainActivity.this,
                        "Erreur API: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}