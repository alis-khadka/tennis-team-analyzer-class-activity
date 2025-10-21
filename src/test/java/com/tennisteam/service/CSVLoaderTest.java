package com.tennisteam.service;

import com.tennisteam.model.Match;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CSVLoaderTest {

    @Test
    void loadMatchesSuccess() {
        String filePath = "/Users/prashant/Official/LSU/semester 4/tennis-team-analyzer/src/main/resources/matches.csv";

        assertDoesNotThrow(() -> CSVLoader.loadMatches(filePath));
    }

//    @Test
//    void loadMatchesFail() {
//        String filePath = "/Users/prashant/Official/LSU/semester 4/tennis-team-analyzer/src/main/resources/matches_non_existent.csv";
//
//        assertThrows(IOException.class, () -> CSVLoader.loadMatches(filePath));
//    }
}