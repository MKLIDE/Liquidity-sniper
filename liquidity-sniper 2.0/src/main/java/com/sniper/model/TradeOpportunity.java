package com.sniper.model;

public class TradeOpportunity {
    private String pair;          // e.g., "ETH/USDC"
    private long amount;          // base amount (minimal units)
    private double profitPercent; // % expected
    private String refId;         // tx hash / signature

    public TradeOpportunity() {}

    public TradeOpportunity(String pair, long amount, double profitPercent, String refId) {
        this.pair = pair;
        this.amount = amount;
        this.profitPercent = profitPercent;
        this.refId = refId;
    }

    public String getPair() { return pair; }
    public void setPair(String pair) { this.pair = pair; }

    public long getAmount() { return amount; }
    public void setAmount(long amount) { this.amount = amount; }

    public double getProfitPercent() { return profitPercent; }
    public void setProfitPercent(double profitPercent) { this.profitPercent = profitPercent; }

    public String getRefId() { return refId; }
    public void setRefId(String refId) { this.refId = refId; }
}
