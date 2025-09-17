package com.sniper.model;

import java.math.BigInteger;
import java.util.Map;

public class MempoolTx {
    public enum Chain { ETH, SOL }

    private Chain chain;
    private String hashOrSig;
    private String toAddress;         // ETH: "to"; SOL: relevant account/program
    private BigInteger value;         // minimal units (wei/lamports)
    private Map<String, Object> meta; // optional decoded info

    public MempoolTx(Chain chain, String hashOrSig, String toAddress, BigInteger value, Map<String, Object> meta) {
        this.chain = chain;
        this.hashOrSig = hashOrSig;
        this.toAddress = toAddress;
        this.value = value;
        this.meta = meta;
    }

    public Chain getChain() { return chain; }
    public String getHashOrSig() { return hashOrSig; }
    public String getToAddress() { return toAddress; }
    public BigInteger getValue() { return value; }
    public Map<String, Object> getMeta() { return meta; }
}

