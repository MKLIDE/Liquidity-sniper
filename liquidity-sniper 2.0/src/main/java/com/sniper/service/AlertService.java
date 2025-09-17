package com.sniper.service;

import com.sniper.config.AppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.client.RestTemplate;

@Service
public class AlertService {

    private final AppConfig appConfig;
    private final RestTemplate http = new RestTemplate();

    @Autowired
    public AlertService(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    public void send(String message) {
        try {
            String token = appConfig.getTelegram().getBot().getToken();
            String chatId = appConfig.getTelegram().getChat().getId();
            if (token == null || token.isBlank() || chatId == null || chatId.isBlank()) return;

            String url = UriComponentsBuilder
                    .fromHttpUrl("https://api.telegram.org/bot" + token + "/sendMessage")
                    .queryParam("chat_id", chatId)
                    .queryParam("text", message)
                    .build().toUriString();

            ResponseEntity<String> res = http.getForEntity(url, String.class);
            // optional: check res.getStatusCode()
        } catch (Exception ignored) { }
    }
}

