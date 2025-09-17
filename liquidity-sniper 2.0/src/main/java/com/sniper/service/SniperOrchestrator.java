package com.sniper.service;

import com.sniper.config.DexPoolProperties;
import com.sniper.model.MempoolTx;
import com.sniper.service.TradeSimulator.SimulationResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class SniperOrchestrator {

    private final MempoolWatcher watcher;
    private final LargeSwapDetector detector;
    private final TradeSimulator simulator;
    private final ExecutionEngine executor;
    private final AlertService alerts;
    private final ThresholdProperties thresholds;
    private final DexPoolProperties pools;

    @Autowired
    public SniperOrchestrator(MempoolWatcher watcher,
                              LargeSwapDetector detector,
                              TradeSimulator simulator,
                              ExecutionEngine executor,
                              AlertService alerts,
                              ThresholdProperties thresholds,
                              DexPoolProperties pools) {
        this.watcher = watcher;
        this.detector = detector;
        this.simulator = simulator;
        this.executor = executor;
        this.alerts = alerts;
        this.thresholds = thresholds;
        this.pools = pools;
    }

    /** Triggered via controller: returns ETH opportunities */
    public List<String> scanEthOnce() {
        List<String> results = new ArrayList<>();
        try {
            List<MempoolTx> pending = watcher.fetchPendingTransactions(ChainType.ETH);
            if (pending.isEmpty()) {
                results.add("No pending ETH transactions found.");
                return results;
            }

            List<MempoolTx> big = detector.filterLargeNotional(pending);
            if (big.isEmpty()) {
                results.add("No large ETH transactions detected.");
                return results;
            }

            for (MempoolTx tx : big) {
                SimulationResult sim = simulator.simulate(tx);
                String msg;
                if (sim.profitable && sim.estProfitUsd.compareTo(thresholds.getTargetProfitUsd()) >= 0) {
                    String txHash = executor.execute(tx);
                    msg = "[ETH] Executed " + pools.getEthPair()
                            + " notional $" + round(sim.notionalUsd)
                            + " estProfit $" + round(sim.estProfitUsd)
                            + " hash: " + txHash;
                } else {
                    msg = "[ETH] Candidate " + pools.getEthPair()
                            + " notional $" + round(sim.notionalUsd)
                            + " estProfit $" + round(sim.estProfitUsd);
                }
                alerts.send(msg);
                results.add(msg);
            }
        } catch (Exception e) {
            e.printStackTrace();
            results.add("Error scanning ETH transactions: " + e.getMessage());
        }
        return results;
}

    /*public List<String> scanEthOnce() {
        List<String> results = new ArrayList<>();
        results.add("[ETH] Mock trade: 1 ETH, estProfit $50, hash: 0xMOCK");
        return results;
    }*/
    /** Triggered via controller: returns SOL opportunities */
    public List<String> scanSolOnce() {
        List<String> results = new ArrayList<>();
        try {
            List<MempoolTx> recent = watcher.fetchPendingTransactions(ChainType.SOLANA_MAINNET);
            if (recent.isEmpty()) {
                results.add("No pending SOL transactions found.");
                return results;
            }

            List<MempoolTx> big = detector.filterLargeNotional(recent);
            if (big.isEmpty()) {
                results.add("No large SOL transactions detected.");
                return results;
            }

            for (MempoolTx tx : big) {
                SimulationResult sim = simulator.simulate(tx);
                String msg = "[SOL] Candidate " + pools.getSolPair()
                        + " notional $" + round(sim.notionalUsd)
                        + " estProfit $" + round(sim.estProfitUsd)
                        + " sig: " + tx.getHashOrSig();
                alerts.send(msg);
                results.add(msg);
            }
        } catch (Exception e) {
            e.printStackTrace();
            results.add("Error scanning SOL transactions: " + e.getMessage());
        }
        return results;
    }

    public String executeProfitableTrade() {
        try {
            List<MempoolTx> pending = watcher.fetchPendingTransactions(ChainType.ETH);
            List<MempoolTx> big = detector.filterLargeNotional(pending);

            for (MempoolTx tx : big) {
                SimulationResult sim = simulator.simulate(tx);
                if (sim.profitable && sim.estProfitUsd.compareTo(thresholds.getTargetProfitUsd()) >= 0) {
                    String txHash = executor.execute(tx);
                    alerts.send("[ETH] Executed trade hash: " + txHash
                            + " notional $" + round(sim.notionalUsd)
                            + " estProfit $" + round(sim.estProfitUsd));
                    return txHash;
                }
            }
            return "No profitable trades found at the moment.";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error executing trade: " + e.getMessage();
        }
    }
    private String round(BigDecimal v) {
        return v.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
    }
}
