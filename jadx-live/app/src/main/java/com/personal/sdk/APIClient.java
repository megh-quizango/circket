package com.personal.sdk;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class APIClient {
    private static Retrofit retrofit;

    public static Retrofit getClient(String str) {
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create()).build();
        retrofit = retrofitBuild;
        return retrofitBuild;
    }
}
