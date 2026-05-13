package dev.jaimeprieto.vwap.core.service;

import dev.jaimeprieto.vwap.core.ports.in.MarketDataListener;
import dev.jaimeprieto.vwap.core.ports.out.VWAPNotifier;
import dev.jaimeprieto.vwap.core.domain.InstrumentStats;
import dev.jaimeprieto.vwap.core.domain.MarketUpdate;
import dev.jaimeprieto.vwap.core.domain.VWAPResult;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RequiredArgsConstructor
public class VWAPService implements MarketDataListener {
    private final VWAPNotifier notifier;
    private final Map<String, InstrumentStats> map = new ConcurrentHashMap<>();

    @Override
    public void onUpdate(MarketUpdate update) {
        var updatedStats = map.compute(update.getInstrumentId(), (key, stats) -> {
            if (stats == null) {
                stats = new InstrumentStats();
            }
            stats.updateBid(update.getBidUnitPrice(), update.getBidSize());
            stats.updateAsk(update.getAskUnitPrice(), update.getAskSize());
            return stats;
        });
        notifier.notify(new VWAPResult(
                update.getInstrumentId(),
                updatedStats.getBidVWAP(),
                updatedStats.getAskVWAP()
        ));
    }
}
