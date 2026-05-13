package dev.jaimeprieto.vwap.core.service;

import dev.jaimeprieto.vwap.core.domain.MarketUpdate;
import dev.jaimeprieto.vwap.core.domain.VWAPResult;
import dev.jaimeprieto.vwap.core.ports.out.VWAPNotifier;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class VWAPServiceTest {

    @Mock
    private VWAPNotifier vwapNotifier;

    @InjectMocks
    private VWAPService vwapService;

    @Test
    void shouldNotifyCorrectVwapResultOnFirstUpdate() {
        MarketUpdate update = new MarketUpdate(
                "EUR/USD",
                "marketId",
                new BigDecimal("1.1000"),
                new BigDecimal("1000"),
                new BigDecimal("1.1010"),
                new BigDecimal("2000")
        );

        vwapService.onUpdate(update);

        ArgumentCaptor<VWAPResult> captor = ArgumentCaptor.forClass(VWAPResult.class);
        verify(vwapNotifier).notify(captor.capture());

        VWAPResult result = captor.getValue();
        assertEquals("EUR/USD", result.getInstrumentId());
        assertEquals(0, new BigDecimal("1.10000000").compareTo(result.getVwapBid()));
        assertEquals(0, new BigDecimal("1.10100000").compareTo(result.getVwapAsk()));
    }

    @Test
    void shouldCalculateCumulativeVwapForMultipleUpdates() {
        MarketUpdate firstUpdate = new MarketUpdate(
                "EUR/USD",
                "marketId",
                new BigDecimal("10"),
                new BigDecimal("1"),
                new BigDecimal("20"),
                new BigDecimal("1")
        );
        MarketUpdate secondUpdate = new MarketUpdate(
                "EUR/USD",
                "marketId",
                new BigDecimal("20"),
                new BigDecimal("1"),
                new BigDecimal("30"),
                new BigDecimal("1")
        );

        vwapService.onUpdate(firstUpdate);
        vwapService.onUpdate(secondUpdate);

        ArgumentCaptor<VWAPResult> captor = ArgumentCaptor.forClass(VWAPResult.class);
        verify(vwapNotifier, times(2)).notify(captor.capture());

        VWAPResult finalResult = captor.getAllValues().get(1);
        assertEquals(0, new BigDecimal("15.00000000").compareTo(finalResult.getVwapBid()));
        assertEquals(0, new BigDecimal("25.00000000").compareTo(finalResult.getVwapAsk()));
    }

    @Test
    void shouldHandleDifferentInstrumentsIndependently() {
        MarketUpdate btcUpdate = new MarketUpdate(
                "BTC/USD",
                "marketId",
                new BigDecimal("50000"),
                new BigDecimal("1"),
                new BigDecimal("50100"),
                new BigDecimal("1")
        );
        MarketUpdate ethUpdate = new MarketUpdate(
                "ETH/USD",
                "marketId",
                new BigDecimal("3000"),
                new BigDecimal("1"),
                new BigDecimal("3100"),
                new BigDecimal("1")
        );

        vwapService.onUpdate(btcUpdate);
        vwapService.onUpdate(ethUpdate);

        ArgumentCaptor<VWAPResult> captor = ArgumentCaptor.forClass(VWAPResult.class);
        verify(vwapNotifier, times(2)).notify(captor.capture());

        assertEquals("BTC/USD", captor.getAllValues().get(0).getInstrumentId());
        assertEquals("ETH/USD", captor.getAllValues().get(1).getInstrumentId());
    }
}