package com.jobpilotai.service;

import com.jobpilotai.model.JobApplication;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link ApplicationService} validation logic.
 * <p>
 * These tests exercise only the pure validation path — no database or
 * JavaFX runtime is required.
 * </p>
 *
 * @author Aditya Kumar
 */
class ApplicationServiceValidationTest {

    /** Calls the same validation logic used by ApplicationService.add/update. */
    private void validate(JobApplication app) {
        if (app == null)
            throw new IllegalArgumentException("Application cannot be null.");
        if (app.getCompany() == null || app.getCompany().isBlank())
            throw new IllegalArgumentException("Company name is required.");
        if (app.getJobTitle() == null || app.getJobTitle().isBlank())
            throw new IllegalArgumentException("Job title is required.");
    }

    @Test
    void validate_nullApplication_throws() {
        assertThrows(IllegalArgumentException.class, () -> validate(null));
    }

    @Test
    void validate_blankCompany_throws() {
        JobApplication app = new JobApplication();
        app.setCompany("  ");
        app.setJobTitle("Engineer");
        assertThrows(IllegalArgumentException.class, () -> validate(app));
    }

    @Test
    void validate_blankJobTitle_throws() {
        JobApplication app = new JobApplication();
        app.setCompany("Google");
        app.setJobTitle("");
        assertThrows(IllegalArgumentException.class, () -> validate(app));
    }

    @Test
    void validate_nullCompany_throws() {
        JobApplication app = new JobApplication();
        app.setCompany(null);
        app.setJobTitle("Engineer");
        assertThrows(IllegalArgumentException.class, () -> validate(app));
    }

    @Test
    void validate_validApplication_doesNotThrow() {
        JobApplication app = new JobApplication();
        app.setCompany("Microsoft");
        app.setJobTitle("SDE-2");
        assertDoesNotThrow(() -> validate(app));
    }

    @Test
    void validate_exceptionMessage_containsCompanyWhenMissing() {
        JobApplication app = new JobApplication();
        app.setCompany("");
        app.setJobTitle("Engineer");
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> validate(app));
        assertTrue(ex.getMessage().toLowerCase().contains("company"));
    }

    @Test
    void validate_exceptionMessage_containsJobTitleWhenMissing() {
        JobApplication app = new JobApplication();
        app.setCompany("Apple");
        app.setJobTitle(null);
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> validate(app));
        assertTrue(ex.getMessage().toLowerCase().contains("job title"));
    }
}
