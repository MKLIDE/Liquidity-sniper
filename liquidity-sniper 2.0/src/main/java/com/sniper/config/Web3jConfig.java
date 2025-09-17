package com.sniper.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.websocket.WebSocketService;

import java.net.ConnectException;

@Configuration
public class Web3jConfig {

    @Bean
    public Web3j web3j() throws ConnectException {
        // Replace with your Alchemy Ethereum WebSocket URL
        String alchemyWsUrl = "wss://eth-mainnet.g.alchemy.com/v2/qsuwyj-Y8DS4KkNeGJhmv";

        WebSocketService wsService = new WebSocketService(alchemyWsUrl, true);
        wsService.connect();

        return Web3j.build(wsService);
    }
}

/*import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.web3j.protocol.Web3j;
//import org.web3j.protocol.http.HttpService;
import org.web3j.protocol.websocket.WebSocketService;

import java.net.ConnectException;

@Configuration
public class Web3jConfig {

    @Bean
    public Web3j web3j(AppConfig props) throws ConnectException {
        // Use WebSocket for pending transactions
        WebSocketService wsService = new WebSocketService(
            props.getRpc().getEth().getWebsocketUrl(), true
        );
        wsService.connect();
        return Web3j.build(wsService);
    }
}*/


