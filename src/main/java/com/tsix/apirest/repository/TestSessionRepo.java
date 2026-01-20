package com.tsix.apirest.repository;

import com.tsix.apirest.entity.enterprise.Enterprise;
import com.tsix.apirest.entity.test.TestSession;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import lombok.NoArgsConstructor;

import java.util.Optional;

@NoArgsConstructor
@ApplicationScoped
public class TestSessionRepo extends CrudRepo<TestSession>{
    public TestSessionRepo(EntityManager e){super(e);}

    public Optional<TestSession> findByEmail(String email){
        return entityManager.createQuery("SELECT t FROM TestSession t WHERE t.emailCandidate = :email", TestSession.class)
                .setParameter("email" , email)
                .getResultList()
                .stream()
                .findFirst();
    }
}
