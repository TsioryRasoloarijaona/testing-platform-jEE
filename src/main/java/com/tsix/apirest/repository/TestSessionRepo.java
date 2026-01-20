package com.tsix.apirest.repository;

import com.tsix.apirest.entity.test.TestSession;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@ApplicationScoped
public class TestSessionRepo extends CrudRepo<TestSession>{
    public TestSessionRepo(EntityManager e){super(e);}
}
