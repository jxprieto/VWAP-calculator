package dev.jaimeprieto.vwap.core.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Getter
@RequiredArgsConstructor
public class InstrumentStats {
    private static final int SCALE = 8;

    private BigDecimal totalBidVolume = BigDecimal.ZERO;
    private BigDecimal totalWeightedBidPrice = BigDecimal.ZERO;
    private BigDecimal totalAskVolume = BigDecimal.ZERO;
    private BigDecimal totalWeightedAskPrice = BigDecimal.ZERO;

    public void updateBid(BigDecimal unitPrice, BigDecimal size) {
        this.totalBidVolume = this.totalBidVolume.add(size);
        this.totalWeightedBidPrice = this.totalWeightedBidPrice.add(unitPrice.multiply(size));
    }

    public void updateAsk(BigDecimal price, BigDecimal size) {
        this.totalAskVolume = this.totalAskVolume.add(size);
        this.totalWeightedAskPrice = this.totalWeightedAskPrice.add(price.multiply(size));
    }

    public BigDecimal getBidVWAP() {
        return totalBidVolume.compareTo(BigDecimal.ZERO) != 0
                ? divide(totalWeightedBidPrice, totalBidVolume)
                : BigDecimal.ZERO;
    }

    public BigDecimal getAskVWAP() {
        return totalAskVolume.compareTo(BigDecimal.ZERO) != 0
                ? divide(totalWeightedAskPrice, totalAskVolume)
                : BigDecimal.ZERO;
    }

    private static BigDecimal divide(BigDecimal numerator, BigDecimal denominator) {
        return numerator.divide(denominator, SCALE, RoundingMode.HALF_UP);
    }
}
