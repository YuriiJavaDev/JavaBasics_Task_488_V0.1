# Equipment Monitoring: Stream-Based Anomaly Detection (JavaBasics_Task_488_V0.1)

## 📖 Description
In industrial monitoring and telemetry applications, isolating specific patterns from raw data streams is a critical requirement. This project implements an anomaly detection filter using the **Java Stream API**. We process a collection of raw integer sensor readings, isolating potentially critical odd values via a `.filter()` predicate. These numeric anomalies are then transformed into structured, human-readable string labels (`"Odd: X"`) using the `.map()` operation and gathered into a new notification list for operator review.

## 📋 Requirements Compliance
- **Data Isolation**: Filtered the baseline collection to retain only odd integer values (`number % 2 != 0`).
- **Data Formatting**: Stringified and labeled each isolated reading using custom text interpolation within `.map()`.
- **Collection Aggregation**: Collected the final formatted string elements into a brand-new list.
- **Context-Aware Dashboard**: Wrapped the output in clear console text representing an operational control board.

## 🚀 Architectural Stack
- Java 17+ (Stream API, String Telemetry, Collectors)

## 🏗️ Implementation Details
- **SensorMonitoringApp**: The main execution dashboard that filters and transforms raw hardware signals.

## 📋 Expected result
```text
=== Scientific Equipment Monitoring Dashboard ===
Raw Sensor Data: [3, 7, 2, 9, 4, 6, 8, 5]
CRITICAL ALERTS GENERATED: [Odd: 3, Odd: 7, Odd: 9, Odd: 5]
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_488/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── SensorMonitoringApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

public class SensorMonitoringApp {

    public static void main(String[] args) {

        List<Integer> readings = List.of(3, 7, 2, 9, 4, 6, 8, 5);

        List<String> oddLabels = readings.stream()
                .filter(reading -> reading % 2 != 0)
                .map(reading -> "Odd: " + reading)
                .collect(Collectors.toList());

        System.out.println("=== Scientific Equipment Monitoring Dashboard ===");
        System.out.println("Raw Sensor Data: " + readings);
        System.out.println("CRITICAL ALERTS GENERATED: " + oddLabels);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
