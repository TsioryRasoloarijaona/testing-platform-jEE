package com.tsix.apirest.dto.req;

import java.time.LocalDateTime;

public class AccessCodeRequestDTO {
    private String candidateEmail;
    private LocalDateTime expiresAt;

    public AccessCodeRequestDTO() {
    }

    public AccessCodeRequestDTO(String candidateEmail, LocalDateTime expiresAt) {
        this.candidateEmail = candidateEmail;
        this.expiresAt = expiresAt;
    }

    public String getCandidateEmail() {
        return candidateEmail;
    }

    public void setCandidateEmail(String candidateEmail) {
        this.candidateEmail = candidateEmail;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
}