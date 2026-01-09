package ua.h01ysh.f1_top_racers_report.models;

public class RacerInfo {
    private final String name;
    private final String team;

    public RacerInfo(String name, String team) {
        this.name = name;
        this.team = team;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }
}