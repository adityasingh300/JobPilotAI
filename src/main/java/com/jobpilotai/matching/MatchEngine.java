package com.jobpilotai.matching;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobpilotai.ai.AiClient;
import com.jobpilotai.logs.AppLogger;

/**
 * Calculates a match score between a parsed resume and a parsed job description.
 */
public class MatchEngine {

    public static class MatchResult {
        public int overallScore;
        public String technicalMatch;
        public String experienceMatch;
        public String educationMatch;
        public String summary;

        public MatchResult(int overallScore, String technicalMatch, String experienceMatch, String educationMatch, String summary) {
            this.overallScore = overallScore;
            this.technicalMatch = technicalMatch;
            this.experienceMatch = experienceMatch;
            this.educationMatch = educationMatch;
            this.summary = summary;
        }
    }

    /**
     * Calculates compatibility using AI heuristics.
     */
    public static MatchResult calculateMatch(String resumeJson, String jobJson) {
        // Fallback or rudimentary calculation without wasting tokens, 
        // OR we can pass it back to Gemini for a full analysis.
        // For Enterprise quality, we pass it to Gemini for a scoring summary.

        String prompt = "Act as an expert technical recruiter. Analyze this Resume against this Job Description.\n" +
                "Provide a JSON response with:\n" +
                "overallScore (integer 0-100)\n" +
                "technicalMatch (short explanation of skill overlap)\n" +
                "experienceMatch (short explanation of experience match)\n" +
                "educationMatch (short explanation of education match)\n" +
                "summary (overall verdict: Excellent, Good, Average, or Needs Improvement, plus one sentence explanation).\n\n" +
                "Resume JSON:\n" + resumeJson + "\n\n" +
                "Job Description JSON:\n" + jobJson;

        try {
            String result = AiClient.getInstance().extractResumeData(prompt); // We reuse the extraction endpoint logic
            
            // Re-parse the result
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(result);
            if (root.has("error") || !root.has("overallScore")) {
                AppLogger.warn("AI match unavailable, using local token-overlap fallback.");
                return calculateOfflineMatch(resumeJson, jobJson);
            }

            int score = root.path("overallScore").asInt(50);
            String tech = root.path("technicalMatch").asText("Not provided");
            String exp = root.path("experienceMatch").asText("Not provided");
            String edu = root.path("educationMatch").asText("Not provided");
            String summary = root.path("summary").asText("No summary provided");

            return new MatchResult(score, tech, exp, edu, summary);
        } catch (Exception e) {
            AppLogger.warn("AI match failed, falling back to local scorer: " + e.getMessage());
            return calculateOfflineMatch(resumeJson, jobJson);
        }
    }

    /**
     * Pure deterministic offline heuristic computing keyword overlap between
     * resume text/JSON and job description text/JSON.
     */
    public static MatchResult calculateOfflineMatch(String resumeText, String jobText) {
        if (resumeText == null || resumeText.isBlank() || jobText == null || jobText.isBlank()) {
            return new MatchResult(0, "Missing input", "Missing input", "Missing input",
                    "Both resume and job description are required.");
        }
        java.util.Set<String> resumeTokens = tokenize(resumeText);
        java.util.Set<String> jobTokens = tokenize(jobText);
        if (jobTokens.isEmpty()) {
            return new MatchResult(0, "0 matched keywords", "N/A", "N/A",
                    "Job description contained no indexable keywords.");
        }
        java.util.List<String> matched = new java.util.ArrayList<>();
        for (String token : jobTokens) {
            if (resumeTokens.contains(token)) {
                matched.add(token);
            }
        }
        int score = (int) Math.min(100, Math.round((matched.size() * 100.0) / jobTokens.size()));
        String verdict = score >= 75 ? "Excellent" : score >= 50 ? "Good" : score >= 25 ? "Average" : "Needs Improvement";
        String sample = matched.subList(0, Math.min(6, matched.size())).toString();
        return new MatchResult(
                score,
                matched.size() + "/" + jobTokens.size() + " keywords matched " + sample,
                "Evaluated via offline keyword heuristic",
                "Evaluated via offline keyword heuristic",
                verdict + " — " + score + "% keyword overlap (offline mode)."
        );
    }

    private static java.util.Set<String> tokenize(String text) {
        java.util.Set<String> stopWords = java.util.Set.of(
                "the", "and", "for", "with", "that", "this", "from", "are", "was",
                "will", "have", "has", "not", "but", "you", "your", "our", "all",
                "json", "skills", "experience", "education", "jobtitle", "company"
        );
        java.util.Set<String> tokens = new java.util.HashSet<>();
        for (String raw : text.toLowerCase().split("[^a-z0-9+#.]+")) {
            if (raw.length() >= 3 && !stopWords.contains(raw)) {
                tokens.add(raw);
            }
        }
        return tokens;
    }
}
