package com.sniper.service;

import com.sniper.model.MempoolTx;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LargeSwapDetector {

    private final PriceCalculator priceCalculator;
    private final ThresholdProperties thresholds;

    @Autowired
    public LargeSwapDetector(PriceCalculator priceCalculator, ThresholdProperties thresholds) {
        this.priceCalculator = priceCalculator;
        this.thresholds = thresholds;
    }

    public List<MempoolTx> filterLargeNotional(List<MempoolTx> txs) {
        return txs.stream().filter(tx -> {
            BigDecimal base = priceCalculator.toBaseAmount(tx);
            BigDecimal notion = priceCalculator.baseToUsd(tx, base);
            return notion.compareTo(thresholds.getMinNotionalUsd()) >= 0;
        }).collect(Collectors.toList());    
    }
}

