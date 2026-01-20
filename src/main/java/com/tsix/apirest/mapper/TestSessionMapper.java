package com.tsix.apirest.mapper;

import com.tsix.apirest.dto.req.TestSessionReq;
import com.tsix.apirest.entity.test.Test;
import com.tsix.apirest.entity.test.TestSession;
import com.tsix.apirest.service.MailService;
import com.tsix.apirest.utils.AccessCodeGenerator;

import java.util.ArrayList;
import java.util.List;

public class TestSessionMapper {
    public static List<TestSession> toEntity(TestSessionReq req){
        List<TestSession> testSessions = new ArrayList<>() ;
        req.getEmailCandidate().forEach( c-> {
                TestSession t = new TestSession() ;
                t.setTest(new Test(req.getTestId()));
                t.setEmailCandidate(c);
                t.setCodeSession(AccessCodeGenerator.generateAccessCode());
                t.setDateExpiration(req.getDateExpiration());
                testSessions.add(t);
            }
        );
        return testSessions ;
    }
}
