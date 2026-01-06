package com.tsix.apirest.repository;

import com.tsix.apirest.entity.test.Question;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import lombok.NoArgsConstructor;

@ApplicationScoped
@NoArgsConstructor
public class QuestionRepo extends CrudRepo<Question>{

    public QuestionRepo(EntityManager entityManager){
        super(entityManager);
    }
}
