package com.example.stockscout.network;

import com.example.stockscout.model.Item;
import com.example.stockscout.model.PickQueue;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    @GET("v3/6e2f7a92-4b55-4a4f-9b8c-123456789abc")
    Call<List<Item>> getItems();

    @POST("v3/pick")
    Call<Void> pushPick(@Body PickQueue pick);
}