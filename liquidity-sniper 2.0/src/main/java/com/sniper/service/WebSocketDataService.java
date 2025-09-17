package com.sniper.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.springframework.stereotype.Service;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import jakarta.annotation.PostConstruct;
import java.net.URI;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@Service
public class WebSocketDataService extends TextWebSocketHandler {

    private final ConcurrentHashMap<String, String> latestPrices = new ConcurrentHashMap<>();
    private final ObjectMapper mapper = new ObjectMapper();
    private final Set<WebSocketSession> frontendSessions = new CopyOnWriteArraySet<>();

    private final String[] trackedSymbols = {"btcusdt", "ethusdt"};

    @PostConstruct
    public void init() {
        for (String symbol : trackedSymbols) {
            startWebSocket(symbol);
        }
    }

    private void startWebSocket(String symbol) {
        try {
            URI uri = new URI("wss://stream.binance.com:9443/ws/" + symbol + "@ticker");

            WebSocketClient client = new WebSocketClient(uri) {
                @Override
                public void onOpen(ServerHandshake handshake) {
                    System.out.println("Connected to Binance WebSocket: " + symbol);
                }

                @Override
                public void onMessage(String message) {
                    try {
                        JsonNode jsonNode = mapper.readTree(message);
                        String price = jsonNode.get("a").asText(); // Ask price
                        String upperSymbol = symbol.toUpperCase();
                        latestPrices.put(upperSymbol, price);

                        // Prepare JSON message to broadcast
                        String broadcastMessage = mapper.writeValueAsString(Map.of(
                            "symbol", upperSymbol,
                            "price", price
                        ));

                        broadcastToFrontend(broadcastMessage);

                    } catch (Exception e) {
                        System.err.println("Parsing error for " + symbol + ": " + e.getMessage());
                    }
                }

                @Override
                public void onClose(int code, String reason, boolean remote) {
                    System.out.println("Binance WebSocket closed for symbol: " + symbol);
                }

                @Override
                public void onError(Exception ex) {
                    System.err.println("Binance WebSocket error for " + symbol + ": " + ex.getMessage());
                }
            };

            client.connect();
        } catch (Exception e) {
            System.err.println("WebSocket connection failed for " + symbol + ": " + e.getMessage());
        }
    }

    private void broadcastToFrontend(String message) {
        for (WebSocketSession session : frontendSessions) {
            try {
                if (session.isOpen()) {
                    session.sendMessage(new TextMessage(message));
                }
            } catch (Exception e) {
                System.err.println("WebSocket broadcast error: " + e.getMessage());
            }
        }
    }

    // Handle client connections from browser
    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        frontendSessions.add(session);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        frontendSessions.remove(session);
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) {
        frontendSessions.remove(session);
    }

    public String getLatestPrice(String symbol) {
        return latestPrices.getOrDefault(symbol.toUpperCase(), "N/A");
    }

    public Map<String, String> getAllPrices() {
        return latestPrices;
    }
}
