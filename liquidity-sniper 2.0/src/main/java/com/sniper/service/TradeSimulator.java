package com.sniper.service;

import com.sniper.model.MempoolTx;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TradeSimulator {

    private final PriceCalculator priceCalculator;

    @Autowired
    public TradeSimulator(PriceCalculator priceCalculator) {
        this.priceCalculator = priceCalculator;
    }

    public SimulationResult simulate(MempoolTx tx) {
        BigDecimal base = priceCalculator.toBaseAmount(tx);
        BigDecimal notionalUsd = priceCalculator.baseToUsd(tx, base);
        BigDecimal profitUsd = priceCalculator.estimateProfitUsd(tx, notionalUsd);

        boolean profitable = profitUsd.compareTo(BigDecimal.ZERO) > 0;
        return new SimulationResult(tx, base, notionalUsd, profitUsd, profitable);
    }

    public static class SimulationResult {
        public final MempoolTx tx;
        public final BigDecimal baseAmount;
        public final BigDecimal notionalUsd;
        public final BigDecimal estProfitUsd;
        public final boolean profitable;

        public SimulationResult(MempoolTx tx, BigDecimal base, BigDecimal notion, BigDecimal profit, boolean profitable) {
            this.tx = tx;
            this.baseAmount = base;
            this.notionalUsd = notion;
            this.estProfitUsd = profit;
            this.profitable = profitable;
        }
    }
}

