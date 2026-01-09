package ua.h01ysh.f1_top_racers_report;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

import ua.h01ysh.f1_top_racers_report.models.RacerInfo;
import ua.h01ysh.f1_top_racers_report.resultformatting.ResultFormatter;
import org.junit.jupiter.api.Test;

public class ResultFormatterTest {
    
    @Test
    void format_shouldReturnFullFormattedReport_whenGivenFullSet() {
        Map<String, RacerInfo> racers = new LinkedHashMap<>();
        racers.put("SVF", new RacerInfo("Sebastian Vettel", "FERRARI"));
        racers.put("DRR", new RacerInfo("Daniel Ricciardo", "RED BULL RACING TAG HEUER"));
        racers.put("VBM", new RacerInfo("Valtteri Bottas", "MERCEDES"));
        racers.put("LHM", new RacerInfo("Lewis Hamilton", "MERCEDES"));
        racers.put("SVM", new RacerInfo("Stoffel Vandoorne", "MCLAREN RENAULT"));
        racers.put("KRF", new RacerInfo("Kimi Raikkonen", "FERRARI"));
        racers.put("FAO", new RacerInfo("Fernando Alonso", "MCLAREN RENAULT"));
        racers.put("SSR", new RacerInfo("Sergey Sirotkin", "WILLIAMS MERCEDES"));
        racers.put("CLF", new RacerInfo("Charles Leclerc", "SAUBER FERRARI"));
        racers.put("SPE", new RacerInfo("Sergio Perez", "FORCE INDIA MERCEDES"));
        racers.put("RGR", new RacerInfo("Romain Grosjean", "HAAS FERRARI"));
        racers.put("PGS", new RacerInfo("Pierre Gasly", "SCUDERIA TORO ROSSO HONDA"));
        racers.put("CSN", new RacerInfo("Carlos Sainz", "RENAULT"));
        racers.put("EOC", new RacerInfo("Esteban Ocon", "FORCE INDIA MERCEDES"));
        racers.put("NHR", new RacerInfo("Nico Hulkenberg", "RENAULT"));
        racers.put("BHR", new RacerInfo("Brendon Hartley", "SCUDERIA TORO ROSSO HONDA"));
        racers.put("MEC", new RacerInfo("Marcus Ericsson", "SAUBER FERRARI"));
        racers.put("LSR", new RacerInfo("Lance Stroll", "WILLIAMS MERCEDES"));
        racers.put("KMG", new RacerInfo("Kevin Magnussen", "HAAS FERRARI"));

        Map<String, Duration> times = new LinkedHashMap<>();
        times.put("SVF", Duration.ofMinutes(1).plusSeconds(4).plusMillis(415));
        times.put("DRR", Duration.ofMinutes(1).plusSeconds(12).plusMillis(13));
        times.put("VBM", Duration.ofMinutes(1).plusSeconds(12).plusMillis(434));
        times.put("LHM", Duration.ofMinutes(1).plusSeconds(12).plusMillis(460));
        times.put("SVM", Duration.ofMinutes(1).plusSeconds(12).plusMillis(463));
        times.put("KRF", Duration.ofMinutes(1).plusSeconds(12).plusMillis(639));
        times.put("FAO", Duration.ofMinutes(1).plusSeconds(12).plusMillis(657));
        times.put("SSR", Duration.ofMinutes(1).plusSeconds(12).plusMillis(706));
        times.put("CLF", Duration.ofMinutes(1).plusSeconds(12).plusMillis(829));
        times.put("SPE", Duration.ofMinutes(1).plusSeconds(12).plusMillis(848));
        times.put("RGR", Duration.ofMinutes(1).plusSeconds(12).plusMillis(930));
        times.put("PGS", Duration.ofMinutes(1).plusSeconds(12).plusMillis(941));
        times.put("CSN", Duration.ofMinutes(1).plusSeconds(12).plusMillis(950));
        times.put("EOC", Duration.ofMinutes(1).plusSeconds(13).plusMillis(28));
        times.put("NHR", Duration.ofMinutes(1).plusSeconds(13).plusMillis(65));
        times.put("BHR", Duration.ofMinutes(1).plusSeconds(13).plusMillis(179));
        times.put("MEC", Duration.ofMinutes(1).plusSeconds(13).plusMillis(265));
        times.put("LSR", Duration.ofMinutes(1).plusSeconds(13).plusMillis(323));
        times.put("KMG", Duration.ofMinutes(1).plusSeconds(13).plusMillis(393));

        String expected = """
 1. Sebastian Vettel  | FERRARI                   | 1:04.415
 2. Daniel Ricciardo  | RED BULL RACING TAG HEUER | 1:12.013
 3. Valtteri Bottas   | MERCEDES                  | 1:12.434
 4. Lewis Hamilton    | MERCEDES                  | 1:12.460
 5. Stoffel Vandoorne | MCLAREN RENAULT           | 1:12.463
 6. Kimi Raikkonen    | FERRARI                   | 1:12.639
 7. Fernando Alonso   | MCLAREN RENAULT           | 1:12.657
 8. Sergey Sirotkin   | WILLIAMS MERCEDES         | 1:12.706
 9. Charles Leclerc   | SAUBER FERRARI            | 1:12.829
10. Sergio Perez      | FORCE INDIA MERCEDES      | 1:12.848
11. Romain Grosjean   | HAAS FERRARI              | 1:12.930
12. Pierre Gasly      | SCUDERIA TORO ROSSO HONDA | 1:12.941
13. Carlos Sainz      | RENAULT                   | 1:12.950
14. Esteban Ocon      | FORCE INDIA MERCEDES      | 1:13.028
15. Nico Hulkenberg   | RENAULT                   | 1:13.065
------------------------------------------------------------
16. Brendon Hartley   | SCUDERIA TORO ROSSO HONDA | 1:13.179
17. Marcus Ericsson   | SAUBER FERRARI            | 1:13.265
18. Lance Stroll      | WILLIAMS MERCEDES         | 1:13.323
19. Kevin Magnussen   | HAAS FERRARI              | 1:13.393
                        """;
     
   String result = ResultFormatter.format(times, racers);

   String cleanExpected = expected.replaceAll("\\r\\n", "\n");
   String cleanResult = result.replaceAll("\\r\\n", "\n");

     assertEquals(cleanExpected, cleanResult);
    }
    
    @Test
    void format_shouldReturnEmptyString_whenNoRacers() {
        Map<String, Duration> times = new LinkedHashMap<>();
        Map<String, RacerInfo> racers = new LinkedHashMap<>();
        
        String result = ResultFormatter.format(times, racers);
        assertEquals("", result);
    }
}
