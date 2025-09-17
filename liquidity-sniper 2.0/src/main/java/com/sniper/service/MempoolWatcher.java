package com.sniper.service;

import com.sniper.config.DexPoolProperties;
import com.sniper.model.MempoolTx;
import com.sniper.model.MempoolTx.Chain;

import io.reactivex.rxjava3.core.Flowable;
import org.p2p.solanaj.core.PublicKey;
import org.p2p.solanaj.rpc.RpcClient;
import org.p2p.solanaj.rpc.RpcException;
import org.p2p.solanaj.rpc.types.SignatureInformation;
import org.p2p.solanaj.rpc.types.config.Commitment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.Transaction;

import java.math.BigInteger;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MempoolWatcher {

    private final Web3j web3j;                 // ETH
    private final RpcClient solanaClient;      // SOL
    private final DexPoolProperties pools;

    @Autowired
    public MempoolWatcher(Web3j web3j, RpcClient solanaClient, DexPoolProperties pools) {
        this.web3j = web3j;
        this.solanaClient = solanaClient;
        this.pools = pools;
    }

    /** Pull pending txs for a chain, filtered to your pool. */
    public List<MempoolTx> fetchPendingTransactions(ChainType chain) {
        switch (chain) {
            case ETH:
                return fetchEthMempool();
            case SOLANA_MAINNET:
            case SOLANA_TESTNET:
            case SOLANA_DEVNET:
            default:
                return fetchSolanaRecent(); // simple poll; not real mempool
        }
    }

    /** ETH: stream pending txs, filter by router/pool 'to' address. */
    private List<MempoolTx> fetchEthMempool() {
        String target = pools.getEthPoolAddress();
        if (target == null) target = "";
        final String targetLc = target.toLowerCase(Locale.ROOT);

        try {
            io.reactivex.Flowable<Transaction> flow = web3j.pendingTransactionFlowable();

            // Take the first 100 transactions matching the pool
            List<Transaction> sample = flow
                    .filter(tx -> tx.getTo() != null && tx.getTo().toLowerCase(Locale.ROOT).equals(targetLc))
                    .take(200)   // <-- fixed: limit by count
                    .toList()
                    .blockingGet();

            return sample.stream()
                    .map(tx -> new MempoolTx(
                            Chain.ETH,
                            tx.getHash(),
                            tx.getTo(),
                            tx.getValue() == null ? BigInteger.ZERO : tx.getValue(),
                            Map.of("from", tx.getFrom())
                    ))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error fetching ETH mempool: " + e.getMessage());
            return Collections.emptyList();
        }
}


    /** SOL: simple recent signatures poll for a target program/account (not true mempool). */
    private List<MempoolTx> fetchSolanaRecent() {
        String filterKey = pools.getSolProgramOrPool();
        if (filterKey == null || filterKey.isBlank()) return Collections.emptyList();

        try {
            List<SignatureInformation> sigs =
                    solanaClient.getApi().getSignaturesForAddress(new PublicKey(filterKey), 100, Commitment.PROCESSED);

            return sigs.stream()
                    .map(sig -> new MempoolTx(
                            Chain.SOL,
                            sig.getSignature(),
                            filterKey,
                            BigInteger.ZERO,
                            Map.of("slot", sig.getSlot())
                    ))
                    .collect(Collectors.toList());
        } catch (RpcException e) {
            System.err.println("Error fetching SOL transactions: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}
