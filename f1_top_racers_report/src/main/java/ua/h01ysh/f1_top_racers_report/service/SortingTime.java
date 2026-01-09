package ua.h01ysh.f1_top_racers_report.service;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import ua.h01ysh.f1_top_racers_report.models.RacerInfo;

public class SortingTime {
    public static Map<String, Duration> sortByLapTime( Map<String, Duration> lapTimes,  Map<String, RacerInfo> resultOfAbbreviations ) {
        Map<String, Duration> sortedMap = lapTimes.entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByValue())
                    .collect(Collectors.toMap(
                            Map.Entry::getKey,
                            Map.Entry::getValue,
                            (e1, e2) -> e1, // Merge function
                            LinkedHashMap::new));

            return sortedMap;
        }
    
}
