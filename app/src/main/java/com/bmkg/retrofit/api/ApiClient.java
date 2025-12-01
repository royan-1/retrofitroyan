package com.bmkg.retrofit.api;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    private static final String BMKG_BASE_URL = "https://api.bmkg.go.id/publik/";
    private static final String IBNUX_BASE_URL = "https://ibnux.github.io/";

    private static Retrofit bmkgRetrofit;
    private static Retrofit ibnuxRetrofit;

    public static Retrofit getBmkgClient() {
        if (bmkgRetrofit == null) {
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .build();

            bmkgRetrofit = new Retrofit.Builder()
                    .baseUrl(BMKG_BASE_URL)
                    .client(okHttpClient)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return bmkgRetrofit;
    }

    public static Retrofit getIbnuxClient() {
        if (ibnuxRetrofit == null) {
            ibnuxRetrofit = new Retrofit.Builder()
                    .baseUrl(IBNUX_BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return ibnuxRetrofit;
    }
}