### You're developing a monitoring system for complex scientific equipment. Among the many readings, you're concerned only about the odd values, as they may indicate potential anomalies.

#### - Each such reading must be clearly labeled so operators can immediately see critical data and respond.

#### - You have a list of numerical readings: [3, 7, 2, 9, 4, 6, 8, 5].

#### - Your task is to take this list, filter it to include only the odd numbers, convert each of them into an informative string like "Odd: X," where X is the original numerical value, and then assemble all these formatted strings into a single list for immediate operator response.

#### - Display this list.

```java

import java.util.List;
import java.util.stream.Collectors;

public class SensorMonitoringApp {
    public static void main(String[] args) {
        // Raw sensor readings
        List<Integer> readings = List.of(3, 7, 2, 9, 4, 6, 8, 5);
        
        // Processing readings via the Stream API:
        // 1) filtering out odd readings,
        // 2) converting them to strings like "Odd: X",
        // 3) collecting them into a new list
        
        // Displaying the resulting list
        System.out.println(oddLabels);
    }
}
```
