package dev.jaimeprieto.vwap.core.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

class InstrumentStatsTest {

    private InstrumentStats stats;

    @BeforeEach
    void setUp() {
        stats = new InstrumentStats();
    }

    @Test
    void shouldReturnZeroInitially() {
        assertEquals(0, BigDecimal.ZERO.compareTo(stats.getBidVWAP()));
        assertEquals(0, BigDecimal.ZERO.compareTo(stats.getAskVWAP()));
    }

    @Test
    void shouldCalculateBidVWAPWithMultipleUpdates() {
        stats.updateBid(new BigDecimal("10.00"), new BigDecimal("2.00"));
        stats.updateBid(new BigDecimal("20.00"), new BigDecimal("3.00"));

        BigDecimal expected = new BigDecimal("16.00000000");
        assertEquals(0, expected.compareTo(stats.getBidVWAP()));
    }

    @Test
    void shouldCalculateAskVWAPWithRounding() {
        stats.updateAsk(new BigDecimal("10.12345678"), new BigDecimal("1.0"));
        stats.updateAsk(new BigDecimal("10.12345679"), new BigDecimal("1.0"));

        BigDecimal expected = new BigDecimal("10.12345679");
        assertEquals(0, expected.compareTo(stats.getAskVWAP()));
    }

    @Test
    void shouldHandleZeroVolume() {
        stats.updateBid(new BigDecimal("100.00"), BigDecimal.ZERO);
        assertEquals(0, BigDecimal.ZERO.compareTo(stats.getBidVWAP()));
    }

    @Test
    void shouldMaintainIndependentStatsForBidAndAsk() {
        stats.updateBid(new BigDecimal("10.00"), new BigDecimal("1.00"));
        stats.updateAsk(new BigDecimal("20.00"), new BigDecimal("1.00"));

        assertEquals(0, new BigDecimal("10.00000000").compareTo(stats.getBidVWAP()));
        assertEquals(0, new BigDecimal("20.00000000").compareTo(stats.getAskVWAP()));
    }
}