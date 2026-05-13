package dev.jaimeprieto.vwap.core.domain;

import lombok.Value;

import java.math.BigDecimal;

@Value
public class VWAPResult {
    String instrumentId;
    BigDecimal vwapBid;
    BigDecimal vwapAsk;
}