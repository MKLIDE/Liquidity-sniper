package com.sniper.service;

import com.sniper.config.DexPoolProperties;
import com.sniper.model.MempoolTx;
import com.sniper.model.TradeOpportunity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static com.sniper.model.MempoolTx.Chain;

@Service
public class OpportunitiesService {

    private final MempoolWatcher mempoolWatcher;
    private final PriceCalculator priceCalculator;
    private final DexPoolProperties pools;

    @Autowired
    public OpportunitiesService(MempoolWatcher mempoolWatcher,
                                PriceCalculator priceCalculator,
                                DexPoolProperties pools) {
        this.mempoolWatcher = mempoolWatcher;
        this.priceCalculator = priceCalculator;
        this.pools = pools;
    }

    /** Fetch opportunities from ETH mempool using your configured pool/router. */
    public List<TradeOpportunity> getLiveOpportunitiesEth() {
        var txs = mempoolWatcher.fetchPendingTransactions(ChainType.ETH);
        final String pair = pools.getEthPair();
        return mapTxsToOpps(txs, pair);
    }

    /** Optionally fetch opportunities from Solana recent signatures (program/pool). */
    public List<TradeOpportunity> getLiveOpportunitiesSolana(ChainType solNet) {
        var txs = mempoolWatcher.fetchPendingTransactions(solNet);
        final String pair = pools.getSolPair();
        return mapTxsToOpps(txs, pair);
    }

    private List<TradeOpportunity> mapTxsToOpps(List<MempoolTx> txs, String pairLabel) {
        return txs.stream()
                .map(tx -> new TradeOpportunity(
                        pairLabel,
                        tx.getValue() == null ? 0L : tx.getValue().longValue(),
                        priceCalculator.estimateProfitPercent(tx, pairLabel),
                        tx.getHashOrSig()
                ))
                .collect(Collectors.toList());
    }
}

