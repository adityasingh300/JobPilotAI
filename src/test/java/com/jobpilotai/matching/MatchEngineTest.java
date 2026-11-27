package com.jobpilotai.matching;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link MatchEngine} offline heuristic scoring.
 *
 * @author Aditya Kumar
 */
class MatchEngineTest {

    @Test
    void calculateOfflineMatch_emptyInput_returnsZeroScore() {
        MatchEngine.MatchResult res = MatchEngine.calculateOfflineMatch("", "Java Spring Boot");
        assertEquals(0, res.overallScore);
    }

    @Test
    void calculateOfflineMatch_nullInput_returnsZeroScore() {
        MatchEngine.MatchResult res = MatchEngine.calculateOfflineMatch("Java Python", null);
        assertEquals(0, res.overallScore);
    }

    @Test
    void calculateOfflineMatch_exactOverlap_returnsHighScore() {
        String resume = "Senior Java Spring Boot Docker Kubernetes PostgreSQL developer";
        String job = "Looking for Java Spring Boot Docker Kubernetes developer";
        MatchEngine.MatchResult res = MatchEngine.calculateOfflineMatch(resume, job);
        assertTrue(res.overallScore >= 75, "Expected high overlap score, got " + res.overallScore);
        assertTrue(res.summary.contains("Excellent"));
    }

    @Test
    void calculateOfflineMatch_noOverlap_returnsZero() {
        String resume = "Graphic designer Adobe Photoshop Illustrator Figma";
        String job = "Embedded Rust firmware microcontroller RTOS";
        MatchEngine.MatchResult res = MatchEngine.calculateOfflineMatch(resume, job);
        assertEquals(0, res.overallScore);
        assertTrue(res.summary.contains("Needs Improvement"));
    }
}
