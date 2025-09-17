package com.sniper.utils;

import com.sniper.model.MempoolTx;
import com.sniper.service.PricingProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.web3j.protocol.Web3j;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

@Component
public class GasUtils {

    private final Web3j web3j;
    private final PricingProperties pricing;

    @Autowired
    public GasUtils(Web3j web3j, PricingProperties pricing) {
        this.web3j = web3j;
        this.pricing = pricing;
    }

    /** Very rough ETH gas USD estimate. Replace with proper estimation per tx type. */
    public BigDecimal estimateGasUsd(MempoolTx.Chain chain) {
        if (chain == MempoolTx.Chain.SOL) {
            // Solana fee pennies-level; model a small fixed USD
            return new BigDecimal("0.01");
        }
        try {
            BigInteger gasPriceWei = web3j.ethGasPrice().send().getGasPrice();
            // assume 200k gas (router swap-like)
            BigInteger gasUnits = BigInteger.valueOf(200_000L);
            BigDecimal feeWei   = new BigDecimal(gasPriceWei).multiply(new BigDecimal(gasUnits));
            BigDecimal feeEth   = feeWei.divide(BigDecimal.TEN.pow(18), 8, RoundingMode.HALF_UP);
            return feeEth.multiply(pricing.getEthUsd());
        } catch (Exception e) {
            // fallback
            return new BigDecimal("2.00"); // rough
        }
        }
}


