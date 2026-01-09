package ua.h01ysh.f1_top_racers_report.resultprinting;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import ua.h01ysh.f1_top_racers_report.service.CalculatingTime;
import ua.h01ysh.f1_top_racers_report.filereading.AbbreviationsReader;
import ua.h01ysh.f1_top_racers_report.filereading.LogReader;
import ua.h01ysh.f1_top_racers_report.models.InfoStorage;
import ua.h01ysh.f1_top_racers_report.models.RacerInfo;
import ua.h01ysh.f1_top_racers_report.resultformatting.ResultFormatter;
import ua.h01ysh.f1_top_racers_report.service.SortingTime;

public class ResultPrinterr {
    public static String print() throws Exception  {
        
       List<String> startLines = LogReader.read("src/main/resources/start.log");
       List<String> endLines = LogReader.read("src/main/resources/end.log");
       List<String> abbrevLines = AbbreviationsReader.read("src/main/resources/abbreviations.txt");

       if (startLines.isEmpty() || endLines.isEmpty() || abbrevLines.isEmpty()) {
           return "One or more input files are empty or missing.";
       }

       Map<String, RacerInfo> racers = AbbreviationsReader.parse(abbrevLines);
       Map<String, LocalDateTime> startTimes = LogReader.parse(startLines);
       Map<String, LocalDateTime> endTimes = LogReader.parse(endLines);

       InfoStorage storage = new InfoStorage();
       storage.setStartTimes(startTimes);
       storage.setEndTimes(endTimes);

       CalculatingTime calculator = new CalculatingTime();
       Map<String, Duration> lapTimes = calculator.timeCalculate(storage);

       Map<String, Duration> sortedLapTimes = SortingTime.sortByLapTime(lapTimes, racers);

       String report = ResultFormatter.format(sortedLapTimes, racers);

       return report;
    }
}

