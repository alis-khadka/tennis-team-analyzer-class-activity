package com.tennisteam.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
//public Match(LocalDate date, String teamA, String teamB, String playerA, String playerB, String scoreA, String scoreB) {
//    this.date = date;
//    this.teamA = teamA;
//    this.teamB = teamB;
//    this.playerA = playerA;
//    this.playerB = playerB;
//    this.scoreA = scoreA;
//    this.scoreB = scoreB;
//}
class MatchTest {

    @Test
    void getDate() {
        Match match = new Match(
                LocalDate.of(2025, 10, 21),
                "team1",
                "team2",
                "player1",
                "player2",
                "10",
                "9"

        );
        assertEquals(LocalDate.of(2025, 10, 21), match.getDate());
    }

    @Test
    void getTeamA() {
        Match match = new Match(
                LocalDate.of(2025, 10, 21),
                "team1",
                "team2",
                "player1",
                "player2",
                "10",
                "9"

        );
        assertEquals("team1", match.getTeamA());
    }

    @Test
    void getTeamB() {
        Match match = new Match(
                LocalDate.of(2025, 10, 21),
                "team1",
                "team2",
                "player1",
                "player2",
                "10",
                "9"

        );
        assertEquals("team2", match.getTeamB());
    }

    @Test
    void getPlayerA() {
        Match match = new Match(
                LocalDate.of(2025, 10, 21),
                "team1",
                "team2",
                "player1",
                "player2",
                "10",
                "9"

        );
        assertEquals("player1", match.getPlayerA());
    }

    @Test
    void getPlayerB() {
        Match match = new Match(
                LocalDate.of(2025, 10, 21),
                "team1",
                "team2",
                "player1",
                "player2",
                "10",
                "9"

        );
        assertEquals("player2", match.getPlayerB());
    }

    @Test
    void getScoreA() {
        Match match = new Match(
                LocalDate.of(2025, 10, 21),
                "team1",
                "team2",
                "player1",
                "player2",
                "10",
                "9"

        );
        assertEquals("10", match.getScoreA());
    }

    @Test
    void getScoreB() {
        Match match = new Match(
                LocalDate.of(2025, 10, 21),
                "team1",
                "team2",
                "player1",
                "player2",
                "10",
                "9"

        );
        assertEquals("9", match.getScoreB());
    }

    static Stream<Arguments> testValues() {
        return Stream.of(
                Arguments.of(null, "team1", "team2", "player1", "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "", "team2", "player1", "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "  ", "team2", "player1", "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), null, "team2", "player1", "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "", "player1", "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", " ", "player1", "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", null, "player1", "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "", "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", " ", "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", null, "player2", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "player1", "", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "player1", " ", "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "player1", null, "10-4", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "player1", "player2", "", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "player1", "player2", " ", "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "player1", "player2", null, "4-9"),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "player1", "player2", "10-4", ""),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "player1", "player2", "10-4", " "),
                Arguments.of(LocalDate.parse("2025-10-10"), "team1", "team2", "player1", "player2", "10-4", null)
        );
    }

    @ParameterizedTest
    @MethodSource("testValues")
    void testFailConditions(LocalDate date, String teamA, String teamB, String playerA, String playerB, String scoreA, String scoreB) {
        assertThrows(IllegalArgumentException.class, () -> new Match(date, teamA, teamB, playerA, playerB, scoreA, scoreB));
    }
}