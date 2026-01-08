package com.tsix.apirest.dto;

import java.time.LocalDateTime;

public class TestSessionResponseDTO {
    private Long sessionId;
    private String testTitle;
    private int durationMinutes;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public TestSessionResponseDTO() {
    }

    public TestSessionResponseDTO(Long sessionId, String testTitle, int durationMinutes, 
                                 LocalDateTime startTime, LocalDateTime endTime) {
        this.sessionId = sessionId;
        this.testTitle = testTitle;
        this.durationMinutes = durationMinutes;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getTestTitle() {
        return testTitle;
    }

    public void setTestTitle(String testTitle) {
        this.testTitle = testTitle;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
}
