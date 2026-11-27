package com.jobpilotai.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link JobApplication}.
 *
 * @author Aditya Kumar
 */
class JobApplicationTest {

    // ── default constructor ──────────────────────────────────────────────────

    @Test
    void defaultConstructor_setsStatusPending() {
        JobApplication app = new JobApplication();
        assertEquals("Pending", app.getStatus());
    }

    @Test
    void defaultConstructor_setsAttemptCountOne() {
        JobApplication app = new JobApplication();
        assertEquals(1, app.getAttemptCount());
    }

    @Test
    void defaultConstructor_setsDateToToday() {
        JobApplication app = new JobApplication();
        assertEquals(LocalDate.now().toString(), app.getDate());
    }

    @Test
    void defaultConstructor_setsTimeNotNull() {
        JobApplication app = new JobApplication();
        assertNotNull(app.getTime());
    }

    // ── parameterised constructor ────────────────────────────────────────────

    @Test
    void parameterisedConstructor_setsAllFields() {
        JobApplication app = new JobApplication(
                "Google", "SWE", "google.com", "https://careers.google.com",
                "Success", "2026-01-01", "10:00:00", "resume.pdf", "Applied online", 1);

        assertEquals("Google",   app.getCompany());
        assertEquals("SWE",      app.getJobTitle());
        assertEquals("google.com", app.getWebsite());
        assertEquals("https://careers.google.com", app.getJobUrl());
        assertEquals("Success",  app.getStatus());
        assertEquals("2026-01-01", app.getDate());
        assertEquals("10:00:00", app.getTime());
        assertEquals("resume.pdf", app.getResumeUsed());
        assertEquals("Applied online", app.getNotes());
        assertEquals(1, app.getAttemptCount());
    }

    // ── setters ──────────────────────────────────────────────────────────────

    @Test
    void setId_persists() {
        JobApplication app = new JobApplication();
        app.setId(42);
        assertEquals(42, app.getId());
    }

    @Test
    void setLocation_persists() {
        JobApplication app = new JobApplication();
        app.setLocation("Bangalore, India");
        assertEquals("Bangalore, India", app.getLocation());
    }

    @Test
    void setSalary_persists() {
        JobApplication app = new JobApplication();
        app.setSalary("₹30 LPA");
        assertEquals("₹30 LPA", app.getSalary());
    }

    @Test
    void setRecruiter_persists() {
        JobApplication app = new JobApplication();
        app.setRecruiter("Jane Recruiter");
        assertEquals("Jane Recruiter", app.getRecruiter());
    }

    // ── equals & hashCode ────────────────────────────────────────────────────

    @Test
    void equals_sameId_returnsTrue() {
        JobApplication a = new JobApplication();
        a.setId(10);
        JobApplication b = new JobApplication();
        b.setId(10);
        assertEquals(a, b);
    }

    @Test
    void equals_differentId_returnsFalse() {
        JobApplication a = new JobApplication();
        a.setId(1);
        JobApplication b = new JobApplication();
        b.setId(2);
        assertNotEquals(a, b);
    }

    @Test
    void hashCode_sameId_equal() {
        JobApplication a = new JobApplication();
        a.setId(5);
        JobApplication b = new JobApplication();
        b.setId(5);
        assertEquals(a.hashCode(), b.hashCode());
    }

    // ── toString ─────────────────────────────────────────────────────────────

    @Test
    void toString_containsCompanyAndStatus() {
        JobApplication app = new JobApplication();
        app.setId(1);
        app.setCompany("Amazon");
        app.setJobTitle("SDE-2");
        app.setStatus("Pending OTP");
        String s = app.toString();
        assertTrue(s.contains("Amazon"));
        assertTrue(s.contains("Pending OTP"));
    }
}
