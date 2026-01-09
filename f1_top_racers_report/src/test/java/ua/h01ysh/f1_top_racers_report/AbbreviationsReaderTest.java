package ua.h01ysh.f1_top_racers_report;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.util.List;
import org.junit.jupiter.api.Test;
import java.util.Map;

import ua.h01ysh.f1_top_racers_report.filereading.AbbreviationsReader;
import ua.h01ysh.f1_top_racers_report.models.RacerInfo;
public class AbbreviationsReaderTest {
    @Test
    void parse_shouldReturnCorrectMap_whenInputIsAbbreviationsLines() {
        List<String> lines = List.of(
                "SVF_Sebastian Vettel_FERRARI",
                "LHM_Lewis Hamilton_MERCEDES"
        );
        Map<String, RacerInfo> result = AbbreviationsReader.parse(lines);

        assertEquals(2, result.size(), "Map must have 2 elements");

        assertTrue(result.containsKey("SVF"), "Map must have key SVF");
        assertTrue(result.containsKey("LHM"), "Map must have key LHM");

        RacerInfo svf = result.get("SVF");
        assertEquals("Sebastian Vettel", svf.getName(), "Name for SVF must be Sebastian Vettel");
        assertEquals("FERRARI", svf.getTeam(), "Team for SVF must be FERRARI");

        RacerInfo lhm = result.get("LHM");
        assertEquals("Lewis Hamilton", lhm.getName(), "Name for LHM must be Lewis Hamilton");
        assertEquals("MERCEDES", lhm.getTeam(), "Team for LHM must be MERCEDES");
    }
    
    @Test
    void readAndParse_shouldReturnCorrectMap_whenFileHasTwoLines() {
        
        List<String> lines = AbbreviationsReader.read("src/test/resources/fileForTest");
        assertFalse(lines.isEmpty(), "File should not be empty");
        assertEquals(2, lines.size(), "File should have 2 lines");

        Map<String, RacerInfo> result = AbbreviationsReader.parse(lines);

        assertTrue(result.containsKey("SVF"), "Map must contain key SVF");
        assertTrue(result.containsKey("LHM"), "Map must contain key LHM");

        RacerInfo svf = result.get("SVF");
        assertEquals("Sebastian Vettel", svf.getName());
        assertEquals("FERRARI", svf.getTeam());

        RacerInfo lhm = result.get("LHM");
        assertEquals("Lewis Hamilton", lhm.getName());
        assertEquals("MERCEDES", lhm.getTeam());
    }

}
