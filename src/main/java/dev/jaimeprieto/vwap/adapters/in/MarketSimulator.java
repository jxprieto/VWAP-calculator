package dev.jaimeprieto.vwap.adapters.in;

import dev.jaimeprieto.vwap.core.domain.MarketUpdate;
import dev.jaimeprieto.vwap.core.ports.in.MarketDataListener;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
public class MarketSimulator {
    private final MarketDataListener listener;
    private final Random random = new Random();
    private final List<String> instruments = List.of("BTC/USD", "ETH/USD", "EUR/USD");
    private final List<String> venues = List.of("BINANCE", "COINBASE", "KRAKEN", "LMAX", "BITSTAMP");

    public void start() {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (String venue : venues) {
                executor.submit(() -> {
                    while (!Thread.currentThread().isInterrupted()) {
                        simulateUpdate(venue);
                        sleepRandomly();
                    }
                });
            }
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void simulateUpdate(String venue) {
        String instrument = instruments.get(random.nextInt(instruments.size()));
        MarketUpdate update = new MarketUpdate(
                instrument,
                venue,
                random(10, 50000),
                random(0.1, 5),
                random(11, 50100),
                random(0.1, 5)
        );
        listener.onUpdate(update);
    }

    private BigDecimal random(double min, double max) {
        return BigDecimal.valueOf(min + (max - min) * random.nextDouble());
    }

    private void sleepRandomly() {
        try {
            TimeUnit.MILLISECONDS.sleep(random.nextInt(200, 1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}