package i4;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.personal.sdk.AppSecure.AESUtil;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Retrofit f2333a;

    public static Retrofit a() {
        if (f2333a == null) {
            Gson gsonCreate = new GsonBuilder().setLenient().create();
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient okHttpClientBuild = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).addInterceptor(httpLoggingInterceptor).build();
            Retrofit.Builder builder2 = new Retrofit.Builder();
            String strDecrypt = AESUtil.decrypt("JXIvtOnwJ7v/k6LlGMsjSIM8BiQ36VJk4q0S1pe8pNo=");
            Objects.requireNonNull(strDecrypt);
            f2333a = builder2.baseUrl(strDecrypt).client(okHttpClientBuild).addConverterFactory(GsonConverterFactory.create(gsonCreate)).build();
        }
        return f2333a;
    }
}
