package com.tsix.apirest.repository;

import com.tsix.apirest.entity.test.TestQuestions;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
@ApplicationScoped
public class TestQuestionRepo extends CrudRepo <TestQuestions>{
    public TestQuestionRepo(){super();}
    public TestQuestionRepo(EntityManager entityManager){
        this.entityManager = entityManager;
    }
}
