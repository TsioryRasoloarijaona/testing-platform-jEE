package com.tsix.apirest.rest;

import com.tsix.apirest.entity.Question;
import com.tsix.apirest.entity.QuestionTypes;
import com.tsix.apirest.repository.QuestionRepo;
import com.tsix.apirest.repository.QuestionTypesRepo;
import com.tsix.apirest.service.TestService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.security.PrivateKey;
import java.util.List;

@Path("/test")
public class TestResource {
    @Inject
    private QuestionRepo questionRepo;
    @Inject
    private QuestionTypesRepo questionTypesRepo;
    @Inject
    private TestService service ;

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
