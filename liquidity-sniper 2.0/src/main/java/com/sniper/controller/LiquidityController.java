package com.sniper.controller;
import java.util.Map;
import java.util.HashMap;

import com.sniper.service.AlertEngineService;
import com.sniper.service.ForexPollingService;
import com.sniper.service.WebSocketDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LiquidityController {

    @Autowired
    private AlertEngineService alertEngineService;

    @Autowired
    private ForexPollingService forexPollingService;

    @Autowired
    private WebSocketDataService webSocketDataService;
    

    @GetMapping("/ping")
    public String ping() {
        return "Liquidity Sniper is live";
    }

    @GetMapping("/health")
    public String health() {
        return "Backend is healthy.";
    }

    @GetMapping("/latest/btcusdt")
    public String getLatestBinancePrice() {
        return webSocketDataService.getLatestPrice("btcusd"); // ← assume this method exists
    }
    //------------------------- Crypto -----------------------
    //Get latest price of one symbol: /api/latest/btcusdt
    @GetMapping("/latest/crypto/{symbol}")
    public Map<String, String> getLatestPrice(@PathVariable String symbol) {
        symbol = symbol.toUpperCase();
        String price = webSocketDataService.getLatestPrice(symbol);
        return Map.of("symbol", symbol, "price", price);
    }

    //Get all tracked Binance symbols: /api/latest
    @GetMapping("/latest/crypto")
    public Map<String, String> getAllPrices() {
        return webSocketDataService.getAllPrices();
    }

    //Get selected symbols only: /api/latest/custom?symbols=btcusdt,ethusdt
    @GetMapping("/latest/custom")
    public Map<String, String> getCustomPrices(@RequestParam String symbols) {
        Map<String, String> result = new HashMap<>();
        String[] symbolArray = symbols.split(",");

        for (String rawSymbol : symbolArray) {
            String symbol = rawSymbol.toUpperCase();
            String price = webSocketDataService.getLatestPrice(symbol);
            result.put(symbol, price);
        }

        return result;
    }
    //---------------------------forex--------------------------------
    @GetMapping("/latest/forex/{symbol}")
    public Map<String, String> getLatestForexPrice(@PathVariable String symbol) {
        String price = forexPollingService.getLatestForexPrice(symbol);
        return Map.of(
                "symbol", symbol.toUpperCase(),
                "price", price
        );
    }

    @GetMapping("/api/latest/forex")
    public Map<String, String> getAllForexPrices() {
        return forexPollingService.getAllLatestForexPrices();
    }

    @GetMapping("/alerts-data")
    public String getAlerts() {
        return "alerting...";//alertEngineService.checkAlerts();
    }

}
    