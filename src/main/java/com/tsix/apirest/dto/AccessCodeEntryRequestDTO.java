package com.tsix.apirest.dto;

public class AccessCodeEntryRequestDTO {
    private String accessCode;

    public AccessCodeEntryRequestDTO() {
    }

    public AccessCodeEntryRequestDTO(String accessCode) {
        this.accessCode = accessCode;
    }

    public String getAccessCode() {
        return accessCode;
    }

    public void setAccessCode(String accessCode) {
        this.accessCode = accessCode;
    }
}
