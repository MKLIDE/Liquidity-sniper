package com.sniper.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "dex")
public class DexPoolProperties {

    /**
     * ETH target pool/router address to watch (checks tx.to)
     * Example: Uniswap V2 Router on mainnet:
     * 0x7a250d5630B4cF539739dF2C5dAcb4c659F2488D
     */
    private String ethPoolAddress = "0x7a250d5630B4cF539739dF2C5dAcb4c659F2488D";

    /**
     * ETH pair label for display/logging purposes
     * Example: "ETH/USDC"
     */
    private String ethPair = "ETH/USDC";

    /**
     * SOL pair label for display/logging purposes
     * Example: "SOL/USDT"
     */
    private String solPair = "SOL/USDT";

    /**
     * Solana program/account to filter on (e.g., Raydium swap program ID)
     * NOTE: Only a single program is supported.
     * Example mainnet Raydium: "EhhTK4DoMenA5d4GCPDTbiLUXWad1u97EVy6DCJ4Bvnz"
     */
    private String solProgramOrPool = "RVKd61ztZW9ZKBLXWvY4gRqiK2JjS2j7K2H9h4mFmFQ";

    // --- Getters & Setters ---

    public String getEthPoolAddress() {
        return ethPoolAddress;
    }

    public void setEthPoolAddress(String ethPoolAddress) {
        this.ethPoolAddress = ethPoolAddress;
    }

    public String getEthPair() {
        return ethPair;
    }

    public void setEthPair(String ethPair) {
        this.ethPair = ethPair;
    }

    public String getSolPair() {
        return solPair;
    }

    public void setSolPair(String solPair) {
        this.solPair = solPair;
    }

    public String getSolProgramOrPool() {
        return solProgramOrPool;
    }

    public void setSolProgramOrPool(String solProgramOrPool) {
        this.solProgramOrPool = solProgramOrPool;
    }
}


