package com.tsix.apirest.dto.res;

import java.time.LocalDateTime;

public class AccessCodeResponseDTO {
    private String code;
    private String candidateEmail;
    private LocalDateTime expiresAt;
    private LocalDateTime createdAt;

    public AccessCodeResponseDTO() {
    }

    public AccessCodeResponseDTO(String code, String candidateEmail, LocalDateTime expiresAt, LocalDateTime createdAt) {
        this.code = code;
        this.candidateEmail = candidateEmail;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}