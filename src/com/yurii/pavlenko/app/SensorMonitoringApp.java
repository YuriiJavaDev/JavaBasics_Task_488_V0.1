package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Application for monitoring equipment readings, filtering anomalies, and generating alerts using Streams.
 */
public class SensorMonitoringApp {

    public static void main(String[] args) {
        // Raw sensor readings from the equipment
        List<Integer> readings = List.of(3, 7, 2, 9, 4, 6, 8, 5);

        // Processing readings via the Stream API pipeline
        List<String> oddLabels = readings.stream()
                // Filter out only odd readings (potential anomalies)
                .filter(reading -> reading % 2 != 0)
                // Convert/Map each number into a formatted text string
                .map(reading -> "Odd: " + reading)
                // Collect the generated alerts into a new list
                .collect(Collectors.toList());

        // Displaying the resulting list on the operator's monitor with clear context
        System.out.println("=== Scientific Equipment Monitoring Dashboard ===");
        System.out.println("Raw Sensor Data: " + readings);
        System.out.println("CRITICAL ALERTS GENERATED: " + oddLabels);
    }
}