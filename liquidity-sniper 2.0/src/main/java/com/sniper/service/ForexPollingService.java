package com.sniper.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.annotation.PostConstruct;

import org.springframework.stereotype.Service;


import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.*;

@Service
public class ForexPollingService {

    private final HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    private final ObjectMapper mapper = new ObjectMapper();

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    // Store latest prices per symbol
    private final ConcurrentHashMap<String, String> latestPrices = new ConcurrentHashMap<>();

    private final String[] trackedSymbols = {"EURUSD", "USDJPY", "GBPUSD"}; // You can expand this list

    @PostConstruct
    public void init() {
        for (String symbol : trackedSymbols) {
            startPollingSymbol(symbol);
        }
    }

    private void startPollingSymbol(String symbol) {
        scheduler.scheduleAtFixedRate(() -> {
            try {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(new URI("https://freeserver.dukascopy.com:5000/api/v1/tick/" + symbol))
                        .header("Accept", "application/json")
                        .GET()
                        .build();

                client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                        .thenApply(HttpResponse::body)
                        .thenAccept(body -> {
                            try {
                                JsonNode node = mapper.readTree(body);
                                String ask = node.get("ask").asText();
                                latestPrices.put(symbol, ask);
                            } catch (Exception e) {
                                System.err.println("Parsing error for " + symbol + ": " + e.getMessage());
                            }
                        });
            } catch (Exception e) {
                System.err.println("Request failed for " + symbol + ": " + e.getMessage());
            }
        }, 0, 15, TimeUnit.SECONDS);
    }

    public String getLatestForexPrice(String symbol) {
        return latestPrices.getOrDefault(symbol.toUpperCase(), "N/A");
    }

    public Map<String, String> getAllLatestForexPrices() {
        return latestPrices;
    }
}
