package ua.h01ysh.f1_top_racers_report;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import ua.h01ysh.f1_top_racers_report.service.CalculatingTime;
import ua.h01ysh.f1_top_racers_report.models.InfoStorage;

public class CalculatingTimeTest {
    @Test
    void timeCalculate_shouldReturnCorrectDuration_whenStartAndEndTimesAreGiven() {
      
        InfoStorage storage = new InfoStorage();
        Map<String, LocalDateTime> startTimes = new HashMap<>();
        Map<String, LocalDateTime> endTimes = new HashMap<>();

        startTimes.put("SVF", LocalDateTime.parse("2018-05-24T12:02:58.123"));
        endTimes.put("SVF", LocalDateTime.parse("2018-05-24T12:04:03.456"));

        storage.setStartTimes(startTimes);
        storage.setEndTimes(endTimes);

        CalculatingTime calculator = new CalculatingTime();
        Map<String, Duration> lapTimes = calculator.timeCalculate(storage);

        assertEquals(1, lapTimes.size(), "Map must contain 1 element");
        
        Duration lap = lapTimes.get("SVF");

        assertEquals(1, lap.toMinutes(), "Duration minutes should be 1");
        assertEquals(5, lap.getSeconds() % 60, "Duration seconds should be 5");
        assertEquals(333, lap.toMillis() % 1000, "Duration milliseconds should be 333");
    }
}
