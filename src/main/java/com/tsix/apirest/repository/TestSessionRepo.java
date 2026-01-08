package com.tsix.apirest.repository;

import com.tsix.apirest.entity.TestSession;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

import java.util.Optional;

@ApplicationScoped
public class TestSessionRepo extends CrudRepo<TestSession> {

    public TestSessionRepo() {
        super();
    }

    public TestSessionRepo(EntityManager entityManager) {
        super(entityManager);
    }

    public Optional<TestSession> findByToken(String token) {
        return entityManager
                .createQuery("SELECT t FROM TestSession t WHERE t.token = :token", TestSession.class)
                .setParameter("token", token)
                .getResultList()
                .stream()
                .findFirst();
    }
}
