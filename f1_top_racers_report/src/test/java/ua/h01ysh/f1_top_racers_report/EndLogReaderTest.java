package ua.h01ysh.f1_top_racers_report;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import ua.h01ysh.f1_top_racers_report.filereading.LogReader;

import org.junit.jupiter.api.Test;

public class EndLogReaderTest {
    @Test
    void parse_shouldReturnCorrectMap_whenInputIsEndLogLines() {
     
        List<String> endLines = Collections.singletonList("SVF2018-05-24_12:04:03.332");
        Map<String, LocalDateTime> result = LogReader.parse(endLines);

        assertEquals(1, result.size(), "Map must contain 1 key");
        assertTrue(result.containsKey("SVF"), "Map must contain key SVF");

        LocalDateTime expectedTime = LocalDateTime.parse("2018-05-24T12:04:03.332");
        assertEquals(expectedTime, result.get("SVF"), "Parsed time should match expected time");
    }
}
