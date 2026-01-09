package ua.h01ysh.f1_top_racers_report.fileparsing;
import java.util.Map;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.HashMap;

public class FileLineParser {
    private static final int ABBREVIATION_START_INDEX = 0;
    private static final int TIMESTAMP_START_INDEX = 3;
    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH:mm:ss.SSS");
    
        public static Map<String, LocalDateTime> parse(List<String> lines) {
            Map<String, LocalDateTime> result = new HashMap<>();
            for (String line : lines) {
                String abbreviation = line.substring(ABBREVIATION_START_INDEX, TIMESTAMP_START_INDEX);
                String timestamp = line.substring(TIMESTAMP_START_INDEX);
                
                LocalDateTime parsedTime = LocalDateTime.parse(timestamp, TIMESTAMP_FORMATTER);
                result.put(abbreviation, parsedTime);
            }
            return result;
        }
    }
