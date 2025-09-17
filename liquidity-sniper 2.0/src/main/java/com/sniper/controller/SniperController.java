package com.sniper.controller;

import com.sniper.service.SniperOrchestrator;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SniperController {

    private final SniperOrchestrator orchestrator;

    @Autowired
    public SniperController(SniperOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }
    @PostMapping("/trade/execute")
    public String executeTrade() {
        return orchestrator.executeProfitableTrade();
    }
    @PostMapping("/test-ethereum")
    public List<String> runEth() {
        return orchestrator.scanEthOnce();
        //return "Triggered ETH scan";
    }

    @PostMapping("/test-solana")
    public List<String> runSol() {
        return orchestrator.scanSolOnce();
        //return "Triggered SOL scan";
    }
}

