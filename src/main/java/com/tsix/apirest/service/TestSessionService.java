package com.tsix.apirest.service;

import com.tsix.apirest.dto.AccessCodeEntryRequestDTO;
import com.tsix.apirest.dto.TestSessionResponseDTO;
import com.tsix.apirest.entity.Test;
import com.tsix.apirest.entity.TestAccessCode;
import com.tsix.apirest.entity.TestSession;
import com.tsix.apirest.entity.TestStatus;
import com.tsix.apirest.exceptions.userExceptions.BadRequestException;
import com.tsix.apirest.repository.TestAccessCodeRepo;
import com.tsix.apirest.repository.TestSessionRepo;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;

@Stateless
public class TestSessionService {

    @Inject
    private TestAccessCodeRepo accessCodeRepo;

    @Inject
    private TestSessionRepo testSessionRepo;

    @Transactional
    public TestSessionResponseDTO createSessionFromAccessCode(AccessCodeEntryRequestDTO requestDTO) {
        // Validate access code input
        if (requestDTO.getAccessCode() == null || requestDTO.getAccessCode().trim().isEmpty()) {
            throw new BadRequestException("Access code is required");
        }

        // Find access code
        TestAccessCode accessCode = accessCodeRepo.findByCode(requestDTO.getAccessCode())
                .orElseThrow(() -> new BadRequestException("Invalid access code"));

        // Validate access code is not expired
        if (accessCode.getExpiresAt() != null && LocalDateTime.now().isAfter(accessCode.getExpiresAt())) {
            throw new BadRequestException("Access code has expired");
        }

        // Validate access code is not already used
        if (accessCode.isUsed()) {
            throw new BadRequestException("Access code has already been used");
        }

        // Get associated test
        Test test = accessCode.getTest();

        // Calculate start and end times
        LocalDateTime startTime = LocalDateTime.now();
        LocalDateTime endTime = startTime.plusMinutes(test.getDurationMinute());

        // Create TestSession
        TestSession session = new TestSession(
                test,
                accessCode,
                accessCode.getCandidateEmail(),
                startTime,
                endTime,
                TestStatus.ACTIVE
        );

        // Persist session
        TestSession savedSession = testSessionRepo.save(session);

        // Mark access code as used
        accessCode.setUsed(true);
        accessCodeRepo.save(accessCode);

        // Map to response DTO
        return mapToResponseDTO(savedSession);
    }

    private TestSessionResponseDTO mapToResponseDTO(TestSession session) {
        return new TestSessionResponseDTO(
                session.getId(),
                session.getTest().getName(),
                session.getTest().getDurationMinute(),
                session.getStartTime(),
                session.getEndTime()
        );
    }
}
