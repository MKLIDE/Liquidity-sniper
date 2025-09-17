package com.sniper.config;

import org.p2p.solanaj.rpc.RpcClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SolanaConfig {

    @Bean
    public RpcClient solanaClient(AppConfig props) {
        return new RpcClient(props.getRpc().getSol().getUrl());
    }
}

