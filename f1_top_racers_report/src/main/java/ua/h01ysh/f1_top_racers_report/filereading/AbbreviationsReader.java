package ua.h01ysh.f1_top_racers_report.filereading;

import java.util.*;
import java.util.stream.Collectors;

import ua.h01ysh.f1_top_racers_report.models.RacerInfo;

public class AbbreviationsReader {

    public static List<String> read(String filePath) {
        return FileLinesReader.read(filePath);
    }

    public static Map<String, RacerInfo> parse(List<String> linesOfAbbreviationsTxt) {
        Map<String, RacerInfo> racersMap = linesOfAbbreviationsTxt.stream()
           .map(line -> line.split("_"))
           .collect(Collectors.toMap(
            arr -> arr[0], //SVF
            arr -> new RacerInfo(arr[1], arr[2]) //Sebastian Vettel, FERRARI
            ));
        return racersMap;
    }
}