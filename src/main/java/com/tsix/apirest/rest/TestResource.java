package com.tsix.apirest.rest;

import com.tsix.apirest.dto.req.TestRequest;
import com.tsix.apirest.dto.res.QuestionResponse;
import com.tsix.apirest.entity.test.Question;
import com.tsix.apirest.entity.test.QuestionTypes;
import com.tsix.apirest.repository.QuestionRepo;
import com.tsix.apirest.repository.QuestionTypesRepo;
import com.tsix.apirest.service.TestService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.UUID;

@Path("/test")
public class TestResource {
    @Inject
    private QuestionRepo questionRepo;
    @Inject
    private QuestionTypesRepo questionTypesRepo;
    @Inject
    private TestService service ;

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

}
