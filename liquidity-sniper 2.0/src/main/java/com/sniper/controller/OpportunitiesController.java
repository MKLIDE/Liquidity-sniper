package com.sniper.controller;

import com.sniper.service.OpportunitiesService;
import com.sniper.service.ChainType;
import com.sniper.model.TradeOpportunity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/opportunities")
public class OpportunitiesController {

    private final OpportunitiesService opportunitiesService;

    @Autowired
    public OpportunitiesController(OpportunitiesService opportunitiesService) {
        this.opportunitiesService = opportunitiesService;
    }

    /** Get live ETH opportunities from your configured pool */
    @GetMapping("/eth")
    public List<TradeOpportunity> getEthOpportunities() {
        return opportunitiesService.getLiveOpportunitiesEth();
    }

    /** Get live SOL opportunities from your configured pool/program */
    @GetMapping("/sol")
    public List<TradeOpportunity> getSolOpportunities(
            @RequestParam(defaultValue = "SOLANA_MAINNET") String network) {

        ChainType solNet;
        try {
            solNet = ChainType.valueOf(network.toUpperCase());
        } catch (IllegalArgumentException e) {
            solNet = ChainType.SOLANA_MAINNET; // fallback
        }

        return opportunitiesService.getLiveOpportunitiesSolana(solNet);
    }
}

