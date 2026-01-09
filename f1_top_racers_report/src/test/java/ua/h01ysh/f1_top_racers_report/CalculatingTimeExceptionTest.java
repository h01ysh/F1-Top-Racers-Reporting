package ua.h01ysh.f1_top_racers_report;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import java.util.Map;
import java.time.LocalDateTime;
import java.util.HashMap;

import ua.h01ysh.f1_top_racers_report.service.CalculatingTime;
import ua.h01ysh.f1_top_racers_report.models.InfoStorage;

public class CalculatingTimeExceptionTest {
    @Test
    void timeCalculate_shouldThrowException_whenStartAndEndHaveDifferentSizes() {
        
        Map<String, LocalDateTime> startTimes = new HashMap<>();
        Map<String, LocalDateTime> endTimes = new HashMap<>();

        startTimes.put("SVF", LocalDateTime.parse("2018-05-24T12:02:58.123"));
        startTimes.put("LHM", LocalDateTime.parse("2018-05-24T12:03:00.000")); //extra racer

        endTimes.put("SVF", LocalDateTime.parse("2018-05-24T12:04:03.456"));

        InfoStorage storage = new InfoStorage();
        storage.setStartTimes(startTimes);
        storage.setEndTimes(endTimes);

        CalculatingTime calculator = new CalculatingTime();

        assertThrows(IllegalStateException.class, () -> calculator.timeCalculate(storage));
    }
}
