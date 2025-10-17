package org.example;

import okhttp3.*;

import java.io.IOException;

public class ApiClient {

    private static final OkHttpClient client = new OkHttpClient();

    public static void main(String[] args) {
        String url = "https://jsonplaceholder.typicode.com/posts";

        HttpUrl.Builder httpBuilder = HttpUrl.parse(url).newBuilder();
        httpBuilder.addQueryParameter("userId", "1"); // przykład parametru GET

        Request request = new Request.Builder()
                .url(httpBuilder.build())
                .header("Accept", "application/json") // nagłówek
                .build();

        try (Response response = client.newCall(request).execute()) {
            System.out.println("Status code: " + response.code());
            System.out.println("Response body: " + response.body().string());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}