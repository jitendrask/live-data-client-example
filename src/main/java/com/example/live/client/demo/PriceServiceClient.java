package com.example.live.client.demo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

/*
Make sure that live-data-example is running
 */
public class PriceServiceClient {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI("http://localhost:8080/prices/aapl"))
                .build();

        client.sendAsync(request, HttpResponse.BodyHandlers.ofLines())
                .thenAccept(response -> {
                    response.body().forEach(line -> {
                        if (line.startsWith("data:")) {
                            String json = line.substring(5).trim();
                            System.out.println("Received update: " + json);
                        }
                    });
                });
        new Scanner(System.in).nextLine();
    }
}
