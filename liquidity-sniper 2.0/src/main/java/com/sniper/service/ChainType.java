package com.sniper.service;

public enum ChainType {
    // Ethereum
    ETH("https://mainnet.infura.io/v3/6019cb0611984cf2afbe573a8b0b7773"),
    // Solana
    SOLANA_MAINNET("https://api.mainnet-beta.solana.com"),
    SOLANA_TESTNET("https://api.testnet.solana.com"),
    SOLANA_DEVNET("https://api.devnet.solana.com");

    private final String rpcUrl;

    ChainType(String rpcUrl) {
        this.rpcUrl = rpcUrl;
    }

    public String getRpcUrl() {
        return rpcUrl;
    }
}

