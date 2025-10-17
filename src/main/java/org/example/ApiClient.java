package org.example;

import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class ApiClient {

    private static final OkHttpClient client = new OkHttpClient();
    private static final Logger logger = LoggerFactory.getLogger(ApiClient.class);

    public static void main(String[] args) {
        String url = "https://jsonplaceholder.typicode.com/posts";

        HttpUrl.Builder httpBuilder = HttpUrl.parse(url).newBuilder();
        httpBuilder.addQueryParameter("userId", "1");

        Request request = new Request.Builder()
                .url(httpBuilder.build())
                .header("Accept", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {
            logger.info("Request URL: {}", request.url());
            logger.info("Response code: {}", response.code());
            if (response.body() != null) {
                logger.info("Response body: {}", response.body().string());
            }
        } catch (IOException e) {
            logger.error("Error during HTTP request", e);
        }
    }
}
