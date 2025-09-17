package com.sniper.model;

import java.math.BigDecimal;
import java.math.BigInteger;

public record TransactionData(
    String hash,
    String pair,
    BigDecimal amount,
    BigDecimal price,
    BigInteger gasPrice
) {}
