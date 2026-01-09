package ua.h01ysh.f1_top_racers_report;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ua.h01ysh.f1_top_racers_report.models.RacerInfo;
import ua.h01ysh.f1_top_racers_report.service.SortingTime;

import org.junit.jupiter.api.Test;

public class SortingTimeTest {
    @Test
    void sortByLapTime_shouldReturnKeysInAscendingOrder_whenLapTimesAreProvided() {
        Map<String, Duration> lapTimes = new HashMap<>();
        lapTimes.put("SVF", Duration.ofSeconds(60));
        lapTimes.put("LHM", Duration.ofSeconds(55));
        lapTimes.put("ALO", Duration.ofSeconds(70));

        Map<String, RacerInfo> racers = new HashMap<>();
        racers.put("SVF", new RacerInfo("Sebastian Vettel", "FERRARI"));
        racers.put("LHM", new RacerInfo("Lewis Hamilton", "MERCEDES"));
        racers.put("ALO", new RacerInfo("Fernando Alonso", "MCLAREN"));

        Map<String, Duration> sortedLapTimes = SortingTime.sortByLapTime(lapTimes, racers);

        List<String> expectedOrder = Arrays.asList("LHM", "SVF", "ALO");
        List<String> actualOrder = new ArrayList<>(sortedLapTimes.keySet());

        assertEquals(expectedOrder, actualOrder, "Keys must be sorted by lap time ascending");

        assertEquals(Duration.ofSeconds(55), sortedLapTimes.get("LHM"));
        assertEquals(Duration.ofSeconds(60), sortedLapTimes.get("SVF"));
        assertEquals(Duration.ofSeconds(70), sortedLapTimes.get("ALO"));
    }

}
