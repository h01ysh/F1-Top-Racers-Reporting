package ua.h01ysh.f1_top_racers_report.filereading;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import ua.h01ysh.f1_top_racers_report.fileparsing.FileLineParser;

public class LogReader {
    public static List<String> read(String filePath) {
        return FileLinesReader.read(filePath);
    }

    public static Map<String, LocalDateTime> parse(List<String> lines) {
        return FileLineParser.parse(lines);
    }

}