package com.example.tp6.api;

import com.example.tp6.model.Categorie;
import com.example.tp6.model.CategorieCreateRequest;
import com.example.tp6.model.Emprunt;
import com.example.tp6.model.HydraCollection;
import com.example.tp6.model.Instrument;
import com.example.tp6.model.InstrumentCreateRequest;
import com.example.tp6.model.LoginRequest;
import com.example.tp6.model.LoginResponse;
import com.example.tp6.model.PanierRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {

    // CATEGORIES
    @GET("api/categories")
    Call<HydraCollection<Categorie>> getProducts();

    @GET("api/categories/{id}")
    Call<Categorie> getCategorieById(@Path("id") int id);

    @Headers({
            "Content-Type: application/ld+json",
            "Accept: application/ld+json"
    })
    @POST("api/categories")
    Call<Categorie> createCategorie(@Body CategorieCreateRequest request);

    @Headers({
            "Content-Type: application/merge-patch+json",
            "Accept: application/ld+json"
    })
    @PATCH("api/categories/{id}")
    Call<Categorie> updateCategorie(
            @Path("id") int id,
            @Body CategorieCreateRequest request
    );

    @DELETE("api/categories/{id}")
    Call<Void> deleteCategorie(@Path("id") int id);

    // INSTRUMENTS
    @GET("api/instruments")
    Call<HydraCollection<Instrument>> getInstrument();

    @GET("api/instruments/{id}")
    Call<Instrument> getInstrumentById(@Path("id") int id);

    @Headers({
            "Content-Type: application/ld+json",
            "Accept: application/ld+json"
    })
    @POST("api/instruments")
    Call<Instrument> createInstrument(@Body InstrumentCreateRequest request);

    @Headers({
            "Content-Type: application/merge-patch+json",
            "Accept: application/ld+json"
    })
    @PATCH("api/instruments/{id}")
    Call<Instrument> updateInstrument(
            @Path("id") int id,
            @Body InstrumentCreateRequest request
    );

    @DELETE("api/instruments/{id}")
    Call<Void> deleteInstrument(@Path("id") int id);


    @POST("api/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @POST("panier/api/panier/valider")
    Call<Void> validerPanier(@Body PanierRequest request);


    @GET("api/user/{id}/emprunts")
    Call<List<Emprunt>> getMesEmprunts(
            @Path("id") int userId
    );
}
