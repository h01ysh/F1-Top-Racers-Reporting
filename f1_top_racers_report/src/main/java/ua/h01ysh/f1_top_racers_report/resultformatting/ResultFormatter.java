package ua.h01ysh.f1_top_racers_report.resultformatting;

import java.time.Duration;
import java.util.Map;

import ua.h01ysh.f1_top_racers_report.models.RacerInfo;

public class ResultFormatter {
    private static final int TOP_DRIVERS_LIMIT = 15;
    private static final String SEPARATOR_LINE = "-".repeat(60);
    
    private static int maxLengthOfNames(Map<String, RacerInfo> racers) {
        return racers.values().stream()
                     .mapToInt(info -> info.getName().length())
                     .max()
                     .orElse(0);
    }
    
    private static int maxLengthOfTeams(Map<String, RacerInfo> racers) {
        return racers.values().stream()
                     .mapToInt(info -> info.getTeam().length())
                     .max()
                     .orElse(0);
    }
    
    public static String format(Map<String, Duration> sortedMap, Map<String, RacerInfo> racers) {
        StringBuilder sb = new StringBuilder();
        int step = 1;
       
        int maxNameLength = maxLengthOfNames(racers);
        int maxTeamLength = maxLengthOfTeams(racers);
               
                
       for (Map.Entry<String, Duration> pair : sortedMap.entrySet()) {
           String abbreviation = pair.getKey();
           Duration lapTime = pair.getValue();
           RacerInfo info = racers.get(abbreviation);
           
           sb.append(String.format(
                   "%2d. %-" + maxNameLength + "s | %-" + maxTeamLength + "s | %s%n",
                   step,
                   info.getName(),
                   info.getTeam(),
                   formatDuration(lapTime)
           ));

           if (step == TOP_DRIVERS_LIMIT) {
               sb.append(SEPARATOR_LINE).append("\n");
           }
           step++;
       }
       return sb.toString();
    }
    
  
    private static String formatDuration(Duration d) {
        long minutes = d.toMinutes();
        long seconds = d.getSeconds() % 60;
        long millis = d.toMillis() % 1000;

        return String.format("%d:%02d.%03d", minutes, seconds, millis);
    }
    
    


}



