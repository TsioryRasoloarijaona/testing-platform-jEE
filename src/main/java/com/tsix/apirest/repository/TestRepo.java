package com.tsix.apirest.repository;

import com.tsix.apirest.entity.test.Test;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@ApplicationScoped
public class TestRepo extends CrudRepo<Test>{
    public TestRepo(EntityManager entityManager) {
        super(entityManager);
    }
}
