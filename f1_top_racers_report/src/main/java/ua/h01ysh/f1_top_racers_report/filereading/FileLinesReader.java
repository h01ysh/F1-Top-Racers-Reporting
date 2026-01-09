package ua.h01ysh.f1_top_racers_report.filereading;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Collectors;
import java.io.IOException;
import java.util.stream.Stream;
import java.util.Collections;

public class FileLinesReader {
    public static List<String> read(String filePath) {
        try (Stream<String> lines = Files.lines(Paths.get(filePath))) {
            return lines.collect(Collectors.toList());
        } catch (IOException e) {
            System.err.println("Cannot read file: " + filePath);
            return Collections.emptyList();
        }
    }
}
