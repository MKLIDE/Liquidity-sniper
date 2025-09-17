package com.sniper.config;
//import org.springframework.web.socket.WebSocketSession;
//import org.springframework.web.socket.handler.TextWebSocketHandler;
//import org.springframework.web.socket.TextMessage;
//import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

import com.sniper.service.WebSocketDataService;
import org.springframework.context.annotation.Configuration;
//import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final WebSocketDataService webSocketDataService;

    public WebSocketConfig(WebSocketDataService webSocketDataService) {
        this.webSocketDataService = webSocketDataService;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(webSocketDataService, "/ws/prices").setAllowedOrigins("*");
    }
}

