package com.livecricket.matchupdate.fastcricketscore.Service;

import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class RetrofitConnectionFantasy {
    static OkHttpClient client;
    static Retrofit retrofit_prediction;

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        client = builder.connectTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).readTimeout(30L, timeUnit).build();
        retrofit_prediction = new Retrofit.Builder().baseUrl(Ad_SharedPref.getString(AdConstValue.App_Fantasy_Base_Url, "")).client(client).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
    }

    public static NewApiServiceFantasy callPrediction() {
        return (NewApiServiceFantasy) retrofit_prediction.create(NewApiServiceFantasy.class);
    }
}
