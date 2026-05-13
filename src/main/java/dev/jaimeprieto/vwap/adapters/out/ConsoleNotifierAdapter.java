package dev.jaimeprieto.vwap.adapters.out;

import dev.jaimeprieto.vwap.core.ports.out.VWAPNotifier;
import dev.jaimeprieto.vwap.core.domain.VWAPResult;

public class ConsoleNotifierAdapter implements VWAPNotifier {
    @Override
    public void notify(VWAPResult result) {
        System.out.printf(
                "VWAP Result for %s: bid: %.2f, ask: %.2f%n",
                result.getInstrumentId(),
                result.getVwapBid(),
                result.getVwapAsk()
        );    }
}
