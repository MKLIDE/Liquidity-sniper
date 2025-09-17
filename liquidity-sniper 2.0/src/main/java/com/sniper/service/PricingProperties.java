package com.sniper.service;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@ConfigurationProperties(prefix = "pricing")
public class PricingProperties {
    private BigDecimal ethUsd = new BigDecimal("3000");
    private BigDecimal solUsd = new BigDecimal("150");

    public BigDecimal getEthUsd() { return ethUsd; }
    public void setEthUsd(BigDecimal ethUsd) { this.ethUsd = ethUsd; }
    public BigDecimal getSolUsd() { return solUsd; }
    public void setSolUsd(BigDecimal solUsd) { this.solUsd = solUsd; }
}

