package dev.jaimeprieto.vwap;

import dev.jaimeprieto.vwap.adapters.in.MarketSimulator;
import dev.jaimeprieto.vwap.core.service.VWAPService;
import dev.jaimeprieto.vwap.adapters.out.ConsoleNotifierAdapter;

public class Main {
    public static void main(String[] args) {
        var notifier = new ConsoleNotifierAdapter();
        var vwapService = new VWAPService(notifier);
        var simulator = new MarketSimulator(vwapService);

        System.out.println("Starting VWAP Real-Time Prototype with Virtual Threads...");
        System.out.println("Processing updates from multiple venues simultaneously[cite: 61]...");
        System.out.println("------------------------------------------------------------");

        simulator.start();
    }
}