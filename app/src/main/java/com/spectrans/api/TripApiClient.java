package com.spectrans.api;

import java.io.IOException;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class TripApiClient {

    private final OkHttpClient client = new OkHttpClient();

    public String getTripJson() {
        Request request = new Request.Builder()
                .url("http://127.0.0.1:8080/api/trip/today")
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {

            if (!response.isSuccessful()) {
                throw new RuntimeException("HTTP error: " + response.code());
            }

            return response.body().string();

        } catch (IOException e) {
            throw new RuntimeException("Network error", e);
        }
    }
    public void completePoint(String json) {

        MediaType JSON = MediaType.get("application/json; charset=utf-8");

        RequestBody body = RequestBody.create(json, JSON);

        Request request = new Request.Builder()
                .url("http://127.0.0.1:8080/api/trip/complete-point")
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {

            if (!response.isSuccessful()) {
                throw new RuntimeException("HTTP error: " + response.code());
            }

        } catch (IOException e) {
            throw new RuntimeException("Network error", e);
        }
    }
}