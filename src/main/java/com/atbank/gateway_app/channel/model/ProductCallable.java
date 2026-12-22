package com.atbank.gateway_app.channel.model;

import com.google.gson.JsonElement;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;

// **************6
// Burada, Product ile ilgili REST api cagrimi icin tanimlar yapildi.
// Devaminda -> ProductService
public interface ProductCallable
{
    @GET("api/product")
    Call<List<JsonElement>> getAll();

    @POST("api/product")
    Call<JsonElement> save(@Body JsonElement product);
}
