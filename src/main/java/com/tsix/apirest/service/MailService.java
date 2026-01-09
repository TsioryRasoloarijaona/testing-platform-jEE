package com.tsix.apirest.service;

import jakarta.ejb.Stateless;

@Stateless
public class MailService {
    
    public void sendAccessCodeEmail(String recipientEmail, String accessCode, String testTitle) {
      
        System.out.println("=== Email Notification ===");
        System.out.println("To: " + recipientEmail);
        System.out.println("Subject: Your Test Access Code");
        System.out.println("Access Code: " + accessCode);
        System.out.println("Test: " + testTitle);
        System.out.println("========================");
    }
}
