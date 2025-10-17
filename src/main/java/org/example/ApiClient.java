package org.example;

import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.IOException;

public class ApiClient {

    private static final OkHttpClient client = new OkHttpClient();
    private static final Logger logger = LoggerFactory.getLogger(ApiClient.class);
    private static final Gson gson = new Gson();

    public static void main(String[] args) {
        String url = "https://jsonplaceholder.typicode.com/posts";

        HttpUrl.Builder httpBuilder = HttpUrl.parse(url).newBuilder();
        httpBuilder.addQueryParameter("userId", "1");

        Request request = new Request.Builder()
                .url(httpBuilder.build())
                .header("Accept", "application/json")
                .build();

        logRequest(request);

        try (Response response = client.newCall(request).execute()) {
            logResponse(response);

            if (response.body() != null) {
                String responseBody = response.body().string();
                JsonArray posts = gson.fromJson(responseBody, JsonArray.class);

                for (int i = 0; i < posts.size(); i++) {
                    JsonObject post = posts.get(i).getAsJsonObject();
                    int id = post.get("id").getAsInt();
                    String title = post.get("title").getAsString();
                    logger.info("Post ID: {}, Title: {}", id, title);
                }
            }

        } catch (IOException e) {
            logger.error("Error during HTTP request", e);
        }
    }

    private static void logRequest(Request request) {
        logger.info("=== HTTP REQUEST ===");
        logger.info("URL: {}", request.url());
        logger.info("Method: {}", request.method());
        logger.info("Headers: {}", request.headers());
        logger.info("===================");
    }

    private static void logResponse(Response response) throws IOException {
        logger.info("=== HTTP RESPONSE ===");
        logger.info("URL: {}", response.request().url());
        logger.info("Status code: {}", response.code());
        if (response.body() != null) {
            logger.info("Response body preview: {}", response.peekBody(500).string());
        }
        logger.info("====================");
    }
}
