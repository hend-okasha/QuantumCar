# Quantum Car Factory

A Java implementation of a car factory system using the **Strategy** and **Factory** design patterns.

## Project Structure

```
src/
├── Engine.java
├── GasolineEngine.java
├── ElectronicEngine.java
├── MixedHybridEngine.java
├── Car.java
├── CarFactory.java
└── Main.java
```

## Design

- **Strategy Pattern** — `Engine` is an interface. Each engine type can be swapped in and out of a `Car` at runtime.
- **Factory Pattern** — `CarFactory` handles object creation for all engine and car types.

## Engine Types

| Class | Behavior |
|---|---|
| `GasolineEngine` | Standard gas engine |
| `ElectronicEngine` | Electric engine |
| `MixedHybridEngine` | Electric below 50 km/h, gas at 50+ km/h |

## Car Operations

| Method | Description |
|---|---|
| `start()` | Starts the car at 0 km/h |
| `stop()` | Stops the car — speed must be 0 first |
| `accelerate()` | Increases speed by 20 km/h (max 200 km/h) |
| `brake()` | Decreases speed by 20 km/h |

## Requirements

- Java 17+
- IntelliJ IDEA (or any Java IDE)
  
