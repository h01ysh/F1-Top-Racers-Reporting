package ua.h01ysh.f1_top_racers_report.models;
import java.util.Map;
import java.time.LocalDateTime;

public class InfoStorage {
    
    private Map<String, LocalDateTime> startTimes; 
    private Map<String, LocalDateTime> endTimes;
    private Map<String, RacerInfo> racers;
    
    public void setStartTimes(Map<String, LocalDateTime> startTimes) {
        this.startTimes = startTimes;
    }

    public void setEndTimes(Map<String, LocalDateTime> endTimes) {
        this.endTimes = endTimes;
       
    }
    public void setRacers (Map<String, RacerInfo> racers) {
        this.racers = racers;
    }
    
    public Map<String, LocalDateTime> getStartTimes() {
        return startTimes;
    }

    public Map<String, LocalDateTime> getEndTimes() {
        return endTimes;
       
    }
    public Map<String, RacerInfo> getRacers() {
        return racers;
    }
}
