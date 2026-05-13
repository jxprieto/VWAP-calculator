# Real-Time VWAP Calculator Prototype

A functional Java 21 prototype designed to calculate the Volume Weighted Average Price (VWAP) in real-time. This application subscribes to market depth updates from multiple simulated venues and processes bidirectional (bid/ask) pricing for various instruments.

## Architecture

The project follows a **Hexagonal Architecture** (Ports and Adapters) pattern to ensure a clean separation of concerns and maintainability:

* **Core (Domain & Service)**: Contains the pure business logic. The VWAP calculation is encapsulated within the domain model to avoid an anemic domain.
* **Ports**: Interfaces defining how the core interacts with the outside world (input) and emits results (output).
* **Infrastructure (Adapters)**: Technical implementations including a multi-threaded market simulator and a console-based notifier.

## Technical Decisions & Fundamentals

* **Financial Precision**: Used `BigDecimal` instead of `double` to prevent binary rounding errors, ensuring the precision required for financial trading systems.
* **Java 21 Virtual Threads**: Leveraged `Virtual Threads` to simulate data streams from multiple venues efficiently, demonstrating up-to-date knowledge of the Java platform.
* **Concurrency & Thread-Safety**: Utilized `ConcurrentHashMap` and atomic updates to ensure calculation accuracy under high-frequency event streams.
* **Simplicity over Over-engineering**: Prioritized readability and clear package structure over premature low-latency optimizations, as per the exercise requirements.

## Assumptions

As the exercise allows for reasonable assumptions, the following were made:
1.  **Global Aggregation**: VWAP is calculated globally per instrument, consolidating volume and price across all received venues.
2.  **In-Memory State**: Instrument statistics are maintained in volatile memory for the duration of the prototype execution.
3.  **Standard VWAP Formula**: Applied the cumulative VWAP calculation:
    *VWAP = Σ (Price * Volume) / Σ Volume*

## Requirements

* **Java 21**
* **Maven 3.9+**
* **Lombok** (Ensure annotation processing is enabled in your IDE)

## Getting Started

### Compile and Test
```bash
mvn clean test