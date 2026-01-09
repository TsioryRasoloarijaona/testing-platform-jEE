package com.tsix.apirest.service;

import com.tsix.apirest.dto.req.AccessCodeRequestDTO;
import com.tsix.apirest.dto.res.AccessCodeResponseDTO;
import com.tsix.apirest.entity.test.Test;
import com.tsix.apirest.entity.test.TestAccessCode;
import com.tsix.apirest.exceptions.userExceptions.AlreadyExistException;
import com.tsix.apirest.exceptions.userExceptions.BadRequestException;
import com.tsix.apirest.repository.TestAccessCodeRepo;
import com.tsix.apirest.repository.TestRepo;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.regex.Pattern;

@Stateless
public class TestAccessCodeService {

    @Inject
    private TestAccessCodeRepo accessCodeRepo;

    @Inject
    private TestRepo testRepo;

    @Inject
    private MailService mailService;

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private static final String CODE_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final int CODE_LENGTH = 6;

    @Transactional
    public AccessCodeResponseDTO generateAccessCode(int testId, AccessCodeRequestDTO requestDTO) {
        // Validate candidate email
        if (requestDTO.getCandidateEmail() == null || requestDTO.getCandidateEmail().trim().isEmpty()) {
            throw new BadRequestException("Candidate email is required");
        }

        if (!isValidEmail(requestDTO.getCandidateEmail())) {
            throw new BadRequestException("Invalid email format");
        }

        // Validate test existence
        Test test = testRepo.findById(Test.class, testId)
                .orElseThrow(() -> new BadRequestException("Test with id " + testId + " not found"));

        // Check if unused access code already exists for this test and email
        Optional<TestAccessCode> existingCode = accessCodeRepo
                .findByTestIdAndCandidateEmailAndNotUsed(testId, requestDTO.getCandidateEmail());

        if (existingCode.isPresent()) {
            throw new AlreadyExistException("An unused access code already exists for this candidate and test");
        }

        // Generate unique access code
        String code = generateUniqueCode();

        // Create TestAccessCode entity
        TestAccessCode accessCode = new TestAccessCode(
                code,
                test,
                requestDTO.getCandidateEmail(),
                requestDTO.getExpiresAt(),
                LocalDateTime.now()
        );

        // Persist
        TestAccessCode savedAccessCode = accessCodeRepo.save(accessCode);

        // Send email to candidate
        sendAccessCodeEmail(savedAccessCode);

        // Map to response DTO
        return mapToResponseDTO(savedAccessCode);
    }

    private boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }

    private String generateUniqueCode() {
        SecureRandom random = new SecureRandom();
        String code;
        int attempts = 0;
        int maxAttempts = 10;

        do {
            StringBuilder sb = new StringBuilder(CODE_LENGTH);
            for (int i = 0; i < CODE_LENGTH; i++) {
                sb.append(CODE_CHARS.charAt(random.nextInt(CODE_CHARS.length())));
            }
            code = sb.toString();
            attempts++;

            if (attempts >= maxAttempts) {
                throw new RuntimeException("Failed to generate unique access code after " + maxAttempts + " attempts");
            }
        } while (accessCodeRepo.findByCode(code).isPresent());

        return code;
    }

    private void sendAccessCodeEmail(TestAccessCode accessCode) {
        // TODO: Implement email sending logic using MailService
        // For now, this is a placeholder
        System.out.println("Sending access code " + accessCode.getCode() + 
                " to " + accessCode.getCandidateEmail());
    }

    private AccessCodeResponseDTO mapToResponseDTO(TestAccessCode accessCode) {
        return new AccessCodeResponseDTO(
                accessCode.getCode(),
                accessCode.getCandidateEmail(),
                accessCode.getExpiresAt(),
                accessCode.getCreatedAt()
        );
    }
}
