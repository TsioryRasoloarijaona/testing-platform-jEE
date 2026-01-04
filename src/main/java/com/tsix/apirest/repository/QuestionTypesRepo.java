package com.tsix.apirest.repository;

import com.tsix.apirest.entity.QuestionTypes;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
@ApplicationScoped
public class QuestionTypesRepo extends CrudRepo<QuestionTypes>{
    public QuestionTypesRepo(){super();}
    public QuestionTypesRepo(EntityManager entityManager){
        this.entityManager = entityManager;
    }
}
