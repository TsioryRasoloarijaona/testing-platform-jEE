package com.tsix.apirest.rest;

import com.tsix.apirest.dto.AccessCodeEntryRequestDTO;
import com.tsix.apirest.dto.TestSessionResponseDTO;
import com.tsix.apirest.entity.TestSession;
import com.tsix.apirest.entity.TestStatus;
import com.tsix.apirest.service.TestSessionService;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalDateTime;
import java.util.List;

@Path("/tests")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CandidateTestResource {

    @PersistenceContext
    private EntityManager entityManager;

    @Inject
    private TestSessionService testSessionService;

    @POST
    @Path("/access")
    @Transactional
    public Response startTestSession(AccessCodeEntryRequestDTO requestDTO) {
        TestSessionResponseDTO responseDTO = testSessionService.createSessionFromAccessCode(requestDTO);
        
        return Response
                .status(Response.Status.CREATED)
                .entity(responseDTO)
                .build();
    }

    @POST
    @Path("/access/legacy")
    @Transactional
    public Response grantAccess(AccessRequest request) {
        if (request == null || request.getToken() == null || request.getToken().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse("Token is required"))
                    .build();
        }

        List<TestSession> sessions = entityManager.createQuery(
                "SELECT t FROM TestSession t WHERE t.token = :token", TestSession.class)
                .setParameter("token", request.getToken())
                .getResultList();

        if (sessions.isEmpty()) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity(new ErrorResponse("Invalid token"))
                    .build();
        }

        TestSession session = sessions.get(0);

        if (session.getTokenExpiresAt() != null && 
            LocalDateTime.now().isAfter(session.getTokenExpiresAt())) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity(new ErrorResponse("Token expired"))
                    .build();
        }

        if (session.isTokenUsed()) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity(new ErrorResponse("Token already used"))
                    .build();
        }

        if (session.getStatus() != TestStatus.ACTIVE) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity(new ErrorResponse("Test is not active"))
                    .build();
        }

        session.setTokenUsed(true);
        entityManager.merge(session);

        return Response.ok(new SuccessResponse("Access granted"))
                .build();
    }

    public static class AccessRequest {
        private String token;

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }
    }

    public static class SuccessResponse {
        private String message;

        public SuccessResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }

    public static class ErrorResponse {
        private String error;

        public ErrorResponse(String error) {
            this.error = error;
        }

        public String getError() {
            return error;
        }

        public void setError(String error) {
            this.error = error;
        }
    }
}
