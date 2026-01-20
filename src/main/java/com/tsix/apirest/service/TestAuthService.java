package com.tsix.apirest.service;

import com.tsix.apirest.dto.req.CandidateAuthReq;
import com.tsix.apirest.entity.enterprise.AdminAccount;
import com.tsix.apirest.entity.test.Test;
import com.tsix.apirest.entity.test.TestSession;
import com.tsix.apirest.exceptions.userExceptions.InvalidCredentialException;
import com.tsix.apirest.repository.TestRepo;
import com.tsix.apirest.repository.TestSessionRepo;
import com.tsix.apirest.security.JwtUtils;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import org.mindrot.jbcrypt.BCrypt;

import java.util.Optional;


@Stateless
public class TestAuthService {
    @Inject
    private TestRepo testRepo;
    @Inject
    private TestSessionRepo testSessionRepo;
    private static final String dummyPassword = "$2a$12$C6UzMDM.H6dfI/f/IKcEeOe4Gk6bZx1vKp2M9U1J0zQeC9Z9e" ;
    public String authManager(CandidateAuthReq candidateAuthReq){
        Optional<TestSession> testSession = testSessionRepo.findByEmail(candidateAuthReq.email()) ;
        String accessCode = (testSession.isPresent())
                ? testSession.get().getCodeSession()
                : dummyPassword ;
        boolean passwordMatches = accessCode.equals(candidateAuthReq.accessCode()) ;
        if (testSession.isPresent() && passwordMatches) {
            long id = testRepo.findById(Test.class, testSession
                            .get()
                            .getTest()
                            .getId())
                    .orElseThrow()
                    .getId();
            return JwtUtils.generateToken(
                    id ,
                    null
            );
        }

        throw new InvalidCredentialException();
    }
}
