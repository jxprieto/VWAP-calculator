package dev.jaimeprieto.vwap.core.domain;

import lombok.Value;

import java.math.BigDecimal;

@Value
public class MarketUpdate {
    String instrumentId;
    String marketId;
    BigDecimal bidUnitPrice;
    BigDecimal bidSize;
    BigDecimal askUnitPrice;
    BigDecimal askSize;
}