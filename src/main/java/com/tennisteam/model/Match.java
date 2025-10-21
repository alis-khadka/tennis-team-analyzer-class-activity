package com.tennisteam.model;

import java.time.LocalDate;

public class Match {
    private LocalDate date;
    private String teamA;
    private String teamB;
    private String playerA;
    private String playerB;
    private String scoreA;
    private String scoreB;

    public Match(LocalDate date, String teamA, String teamB, String playerA, String playerB, String scoreA, String scoreB) {
        if (date == null) throw new IllegalArgumentException("Date cannot be null");
        if (teamA == null || teamA.isBlank()) throw new IllegalArgumentException("Team A cannot be null or blank");
        if (teamB == null || teamB.isBlank()) throw new IllegalArgumentException("Team B cannot be null or blank");
        if (playerA == null || playerA.isBlank()) throw new IllegalArgumentException("Player A cannot be null or blank");
        if (playerB == null || playerB.isBlank()) throw new IllegalArgumentException("Player B cannot be null or blank");
        if (scoreA == null || scoreA.isBlank()) throw new IllegalArgumentException("Score cannot be null or blank");
        if (scoreB == null || scoreB.isBlank()) throw new IllegalArgumentException("Score cannot be null or blank");
        this.date = date;
        this.teamA = teamA;
        this.teamB = teamB;
        this.playerA = playerA;
        this.playerB = playerB;
        this.scoreA = scoreA;
        this.scoreB = scoreB;
    }

    public LocalDate getDate() { return date; }
    public String getTeamA() { return teamA; }
    public String getTeamB() { return teamB; }
    public String getPlayerA() { return playerA; }
    public String getPlayerB() { return playerB; }
    public String getScoreA() { return scoreA; }
    public String getScoreB() { return scoreB; }
}
