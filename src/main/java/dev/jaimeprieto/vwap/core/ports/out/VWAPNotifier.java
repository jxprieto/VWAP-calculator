package dev.jaimeprieto.vwap.core.ports.out;

import dev.jaimeprieto.vwap.core.domain.VWAPResult;

public interface VWAPNotifier {
    void notify(VWAPResult result);
}
