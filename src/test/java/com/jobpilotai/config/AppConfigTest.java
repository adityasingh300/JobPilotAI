package com.jobpilotai.config;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link AppConfig} constants.
 *
 * @author Aditya Kumar
 */
class AppConfigTest {

    @Test
    void appName_isJobPilotAI() {
        assertEquals("JobPilotAI", AppConfig.APP_NAME);
    }

    @Test
    void appVersion_notBlank() {
        assertFalse(AppConfig.APP_VERSION.isBlank());
    }

    @Test
    void appAuthor_isAdityaKumar() {
        assertEquals("Aditya Kumar", AppConfig.APP_AUTHOR);
    }

    @Test
    void appAuthorLinkedIn_containsAdityaKumar6() {
        assertTrue(AppConfig.APP_AUTHOR_LINKEDIN.contains("aditya-kumar6"));
    }

    @Test
    void appAuthorGitHub_containsAdityasingh300() {
        assertTrue(AppConfig.APP_AUTHOR_GITHUB.contains("adityasingh300"));
    }

    @Test
    void pageSize_greaterThanZero() {
        assertTrue(AppConfig.PAGE_SIZE > 0);
    }

    @Test
    void defaultTimeout_greaterThanZero() {
        assertTrue(AppConfig.DEFAULT_TIMEOUT > 0);
    }

    @Test
    void defaultMaxRetries_atLeastOne() {
        assertTrue(AppConfig.DEFAULT_MAX_RETRIES >= 1);
    }

    @Test
    void statusConstants_notBlank() {
        assertFalse(AppConfig.STATUS_SUCCESS.isBlank());
        assertFalse(AppConfig.STATUS_FAILED.isBlank());
        assertFalse(AppConfig.STATUS_PENDING.isBlank());
        assertFalse(AppConfig.STATUS_PENDING_OTP.isBlank());
        assertFalse(AppConfig.STATUS_PENDING_CAPTCHA.isBlank());
        assertFalse(AppConfig.STATUS_ALREADY_APPLIED.isBlank());
    }

    @Test
    void reportTypes_notBlank() {
        assertFalse(AppConfig.REPORT_MANUAL.isBlank());
        assertFalse(AppConfig.REPORT_HOURLY.isBlank());
        assertFalse(AppConfig.REPORT_FINAL.isBlank());
    }

    @Test
    void windowDimensions_valid() {
        assertTrue(AppConfig.DEFAULT_WIDTH  >= AppConfig.MIN_WIDTH);
        assertTrue(AppConfig.DEFAULT_HEIGHT >= AppConfig.MIN_HEIGHT);
    }
}
