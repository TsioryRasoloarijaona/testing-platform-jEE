package com.tsix.apirest.repository;

import com.tsix.apirest.entity.Test;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@ApplicationScoped
public class TestRepo extends CrudRepo<Test>{
    public TestRepo(EntityManager entityManager) {
        super(entityManager);
    }
}
