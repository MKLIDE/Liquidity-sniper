package com.sniper.service;

import com.sniper.model.MempoolTx;
import com.sniper.model.TradeOpportunity;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.json.JSONObject;

@Service
public class ExecutionEngine {

    // TODO: wire wallets, private relays, bundle builders, Flashbots-like flow or Sol priority fees

    public String execute(MempoolTx tx) {
        // For now, pretend we submitted a bundle and got a hash
        return "0xSIMULATED_" + tx.getHashOrSig();
    }
    public TradeOpportunity testSolana() {
        String rpcUrl = "https://api.mainnet-beta.solana.com";
        String raydiumProgram = "EhhTK4DoMenA5d4GCPDTbiLUXWad1u97EVy6DCJ4Bvnz"; // replace with actual Raydium program ID

        RestTemplate rest = new RestTemplate();
        JSONObject req = new JSONObject();
        req.put("jsonrpc", "2.0");
        req.put("id", 1);
        req.put("method", "getSignaturesForAddress");
        req.put("params", new Object[]{raydiumProgram, new JSONObject()});

        String res = rest.postForObject(rpcUrl, req.toString(), String.class);
        JSONObject json = new JSONObject(res);

        // Parse first signature
        String sig = json.getJSONArray("result").getJSONObject(0).getString("signature");
        System.out.println("Latest Raydium transaction: " + sig);
        //String sig1 = req.put("params", new Object[]{raydiumProgram, new JSONObject().put("limit", 1)}).toString("signature");

        return new TradeOpportunity("SOL/USDC", 5000, 23.45,sig);
    }
    public TradeOpportunity testEthereum() {
        String infuraKey = "https://eth-mainnet.g.alchemy.com/v2/qsuwyj-Y8DS4KkNeGJhmv";
        String method = "eth_getBlockByNumber";

        RestTemplate rest = new RestTemplate();
        JSONObject req = new JSONObject();
        req.put("jsonrpc", "2.0");
        req.put("id", 1);
        req.put("method", method);
        req.put("params", new Object[]{"latest", true});

        String res = rest.postForObject(infuraKey, req.toString(), String.class);
        JSONObject json = new JSONObject(res);

        int txCount = json.getJSONObject("result").getJSONArray("transactions").length();
        String hash = json.getJSONObject("result")
                        .getJSONArray("transactions")
                        .getJSONObject(0)
                        .getString("hash");

        System.out.println("Ethereum latest block tx count: " + txCount);

        return new TradeOpportunity("ETH/USDT", txCount, 1850.00, hash);
    }

}


