package ua.h01ysh.f1_top_racers_report.service;

import java.time.LocalDateTime;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import ua.h01ysh.f1_top_racers_report.models.InfoStorage;

public class CalculatingTime {
    public Map<String, Duration> timeCalculate(InfoStorage storage) {
        Map<String, LocalDateTime> start = storage.getStartTimes();
        Map<String, LocalDateTime> end = storage.getEndTimes();
        
        if (!start.keySet().equals(end.keySet())) {
            throw new IllegalStateException("Start and end times dont match!");
        }
        
        Map<String, Duration> lapTimes = new HashMap<>();
        
        for (String abbreviation : start.keySet()) {
            LocalDateTime startTime = start.get(abbreviation);
            LocalDateTime endTime = end.get(abbreviation);
            
            Duration lap = Duration.between(startTime, endTime);
            lapTimes.put(abbreviation, lap);
        }

        return lapTimes;
    }
        
    }

