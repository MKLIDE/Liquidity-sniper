package com.sniper.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AlertEngineService {

    public void evaluate(String symbol, String price) {
        // Basic rule: alert if price > 70k for BTC for demo purposes
        if ("BTCUSDT".equalsIgnoreCase(symbol) && Double.parseDouble(price) > 70000) {
            System.out.println("ALERT: BTC price crossed 70k: " + price);
        }
    }
    //Telegram Bot Alert
    public void sendTelegramAlert(String message) {
        String botToken = System.getenv("TELEGRAM_BOT_TOKEN");
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://api.telegram.org/bot" + botToken + "/sendMessage?chat_id=123&text=" + message;
        restTemplate.getForObject(url, String.class);
    }
}