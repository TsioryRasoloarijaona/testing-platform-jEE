package com.tsix.apirest.rest;

import com.tsix.apirest.dto.req.TestRequest;
import com.tsix.apirest.dto.res.QuestionResponse;
import com.tsix.apirest.dto.req.AccessCodeRequestDTO;
import com.tsix.apirest.dto.res.AccessCodeResponseDTO;
import com.tsix.apirest.entity.test.Question;
import com.tsix.apirest.entity.test.QuestionTypes;
import com.tsix.apirest.exceptions.userExceptions.ForbiddenException;
import com.tsix.apirest.repository.QuestionRepo;
import com.tsix.apirest.repository.QuestionTypesRepo;
import com.tsix.apirest.security.Secured;
import com.tsix.apirest.service.TestAccessCodeService;
import com.tsix.apirest.service.TestService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.inject.Inject;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@Path("/test")
public class TestResource {
    @Inject
    private QuestionRepo questionRepo;
    @Inject
    private QuestionTypesRepo questionTypesRepo;
    @Inject
    private TestService service;
    @Inject
    private TestAccessCodeService accessCodeService;

    @POST
    @Consumes("application/json")
    @Transactional
    public Response insertTest(TestRequest testRequest){
        String saved = service.insertTest(testRequest) ;
        return Response
                .status(201)
                .entity(saved)
                .build() ;

    }

    @POST
    @Path("/questions")
    @Consumes("application/json")
    @Transactional
    @Produces(MediaType.APPLICATION_JSON)
    public Response insertQuestions(Question question){
        String saved = service.insertQuestionAnswer(question) ;
        return Response
                .status(201)
                .entity(saved)
                .build() ;
    }

    @GET
    @Path("/questions")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getQuestions(){
        List<QuestionResponse> questions = service.allQuestion() ;
        return Response
                .ok()
                .entity(questions)
                .build() ;
    }

    @GET
    @Path("/questions/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getQuestionsByEnterprise(@PathParam("id") UUID id){
        List<QuestionResponse> questions = service.allQuestionByEnterpriseId(id) ;
        return Response
                .ok()
                .entity(questions)
                .build() ;
    }

    @POST
    @Path("/question/type")
    @Consumes("application/json")
    @Transactional
    public Response insertQuestionType(List<QuestionTypes> types){
        List<QuestionTypes> q = questionTypesRepo.saveAll(types) ;
        return Response
                .status(201)
                .entity(q)
                .build() ;
    }

    @POST
    @Path("/question/types")
    @Consumes("application/json")
    @Transactional
    public Response insertQuestionTypes(QuestionTypes types){
        QuestionTypes q = questionTypesRepo.save(types) ;
        return Response
                .status(201)
                .entity(q)
                .build() ;
    }

    @POST
    @Path("/{testId}/access-codes")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Secured
    @Transactional
    public Response generateAccessCode(
            @PathParam("testId") int testId,
            AccessCodeRequestDTO requestDTO,
            @Context HttpServletRequest request) {
        
        // Verify admin authentication
        extractAdminIdFromToken(request);
        
        AccessCodeResponseDTO responseDTO = accessCodeService.generateAccessCode(testId, requestDTO);
        
        return Response
                .status(Response.Status.CREATED)
                .entity(responseDTO)
                .build();
    }

    private long extractAdminIdFromToken(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("test_token".equals(cookie.getName())) {
                    String token = cookie.getValue();
                    String secret = System.getenv("SECRET");
                    var key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
                    
                    Claims claims = Jwts.parser()
                            .verifyWith(key)
                            .build()
                            .parseSignedClaims(token)
                            .getPayload();
                    
                    return Long.parseLong(claims.getSubject());
                }
            }
        }
        throw new ForbiddenException("No valid authentication token found");
    }

}
