
package com.sniper.service;

import com.sniper.model.MempoolTx;
import com.sniper.utils.GasUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

@Service
public class PriceCalculator {

    private final PricingProperties pricing;
    private final GasUtils gasUtils;

    @Autowired
    public PriceCalculator(PricingProperties pricing, GasUtils gasUtils) {
        this.pricing = pricing;
        this.gasUtils = gasUtils;
    }

    /** Rough base amount from tx.value (wei→ETH, lamports→SOL). */
    public BigDecimal toBaseAmount(MempoolTx tx) {
        BigInteger v = tx.getValue() == null ? BigInteger.ZERO : tx.getValue();
        if (tx.getChain() == MempoolTx.Chain.ETH) {
            return new BigDecimal(v).divide(BigDecimal.TEN.pow(18), 8, RoundingMode.HALF_UP);
        } else {
            return new BigDecimal(v).divide(BigDecimal.valueOf(1_000_000_000L), 8, RoundingMode.HALF_UP);
        }
    }

    /** Convert base (ETH/SOL) to USD using rough pricing config. */
    public BigDecimal baseToUsd(MempoolTx tx, BigDecimal baseAmount) {
        BigDecimal px = tx.getChain() == MempoolTx.Chain.ETH
                ? pricing.getEthUsd()
                : pricing.getSolUsd();
        return baseAmount.multiply(px);
    }

    /** Quick-and-dirty profit estimator:
     *  notionalUsd * (edge%) - fees - gasUsd.
     *  Edge=0.2% default; adjust for your strategy.
     */
    public BigDecimal estimateProfitUsd(MempoolTx tx, BigDecimal notionalUsd) {
        BigDecimal assumedEdge = new BigDecimal("0.002");   // 0.2%
        BigDecimal dexFees     = notionalUsd.multiply(new BigDecimal("0.0005")); // 5 bps
       
        BigDecimal gasUsd = gasUtils.estimateGasUsd(tx.getChain());

        return notionalUsd.multiply(assumedEdge).subtract(dexFees).subtract(gasUsd);
    }

    /** For your OpportunitiesService (kept for compatibility). */
    public double estimateProfitPercent(MempoolTx tx, String pairLabel) {
        BigDecimal base = toBaseAmount(tx);
        BigDecimal notion = baseToUsd(tx, base);
        BigDecimal profitUsd = estimateProfitUsd(tx, notion);
        if (notion.compareTo(BigDecimal.ZERO) == 0) return 0.0;
        return profitUsd.divide(notion, 6, RoundingMode.HALF_UP).multiply(new BigDecimal("100")).doubleValue();
    }
}
