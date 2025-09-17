package com.sniper.service;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@ConfigurationProperties(prefix = "thresholds")
public class ThresholdProperties {
    private BigDecimal minNotionalUsd = new BigDecimal("5000");
    private BigDecimal targetProfitUsd = new BigDecimal("50");

    public BigDecimal getMinNotionalUsd() { return minNotionalUsd; }
    public void setMinNotionalUsd(BigDecimal v) { this.minNotionalUsd = v; }
    public BigDecimal getTargetProfitUsd() { return targetProfitUsd; }
    public void setTargetProfitUsd(BigDecimal v) { this.targetProfitUsd = v; }
}

