package com.atbank.gateway_app.channel.model;

import com.google.gson.JsonElement;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;

public interface TransactionCallable
{

    @GET("api/transaction")
    Call<List<JsonElement>> getAll();

    @DELETE("api/transaction/{id}")
    Call<String> deleteById(@Path("id") Integer id);

    @POST("api/transaction")
    Call<JsonElement> save(@Body JsonElement transaction);
}
