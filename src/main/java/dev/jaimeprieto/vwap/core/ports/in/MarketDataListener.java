package dev.jaimeprieto.vwap.core.ports.in;

import dev.jaimeprieto.vwap.core.domain.MarketUpdate;

public interface MarketDataListener {
    void onUpdate(MarketUpdate update);
}
