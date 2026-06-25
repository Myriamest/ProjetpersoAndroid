package com.example.tp6.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp6.R;
import com.example.tp6.api.ApiClient;
import com.example.tp6.model.LoginRequest;
import com.example.tp6.model.LoginResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private static final String TAG = "LOGIN_DEBUG";

    private EditText etEmail;
    private EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);

        boolean isLogged = prefs.getBoolean("isLogged", false);
        int userId = prefs.getInt("user_id", -1);

        Log.d(TAG, "Auto-login: isLogged=" + isLogged + " userId=" + userId);

        if (isLogged && userId != -1) {
            startActivity(new Intent(this, InstrumentListActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        Button btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(v -> login());
    }

    private void login() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this,
                    "Tous les champs sont obligatoires",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        LoginRequest request = new LoginRequest(email, password);

        ApiClient.getApi()
                .login(request)
                .enqueue(new Callback<LoginResponse>() {

                    @Override
                    public void onResponse(Call<LoginResponse> call,
                                           Response<LoginResponse> response) {

                        Log.d(TAG, "HTTP = " + response.code());

                        if (response.isSuccessful() && response.body() != null) {

                            LoginResponse body = response.body();

                            Log.d(TAG, "LOGIN OK userId=" + body.getUserId());

                            SharedPreferences prefs = getSharedPreferences("auth", MODE_PRIVATE);

                            prefs.edit()
                                    .putBoolean("isLogged", true)
                                    .putInt("user_id", body.getUserId())
                                    .putInt("quota", body.getQuota())
                                    .putInt("used", body.getUsed())
                                    .putString("abonnement", body.getAbonnement())
                                    .apply();



                            startActivity(new Intent(LoginActivity.this, InstrumentListActivity.class));
                            finish();

                        } else {

                            // 🔥 IMPORTANT : afficher erreur backend
                            try {
                                String errorBody = response.errorBody() != null
                                        ? response.errorBody().string()
                                        : "null";

                                Log.e(TAG, "LOGIN ERROR BODY = " + errorBody);

                            } catch (Exception e) {
                                Log.e(TAG, "ERROR reading body", e);
                            }

                            Toast.makeText(LoginActivity.this,
                                    "Login refusé (" + response.code() + ")",
                                    Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<LoginResponse> call,
                                          Throwable t) {

                        Log.e(TAG, "API ERROR", t);

                        Toast.makeText(LoginActivity.this,
                                "Erreur réseau: " + t.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}