package ua.h01ysh.f1_top_racers_report;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import ua.h01ysh.f1_top_racers_report.filereading.LogReader;

import org.junit.jupiter.api.Test;

public class StartLogReaderTest {
    @Test
    void parse_shouldReturnCorrectMap_whenInputIsStartLogLines() {
        
        List<String> startLines = Collections.singletonList("SVF2018-05-24_12:02:58.917");
        Map<String, LocalDateTime> result = LogReader.parse(startLines);

        assertEquals(1, result.size(), "Map must contain 1 key");
        assertTrue(result.containsKey("SVF"), "Map must contain key SVF");

        LocalDateTime expectedTime = LocalDateTime.parse("2018-05-24T12:02:58.917");
        assertEquals(expectedTime, result.get("SVF"), "Parsed time should match expected time");
    }
}
