package com.tsix.apirest.repository;

import com.tsix.apirest.entity.test.TestAccessCode;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

import java.util.Optional;

@ApplicationScoped
public class TestAccessCodeRepo extends CrudRepo<TestAccessCode> {

    public TestAccessCodeRepo() {
        super();
    }

    public TestAccessCodeRepo(EntityManager entityManager) {
        super(entityManager);
    }

    public Optional<TestAccessCode> findByCode(String code) {
        return entityManager
                .createQuery("SELECT t FROM TestAccessCode t WHERE t.code = :code", TestAccessCode.class)
                .setParameter("code", code)
                .getResultList()
                .stream()
                .findFirst();
    }

    public Optional<TestAccessCode> findByTestIdAndCandidateEmailAndNotUsed(int testId, String candidateEmail) {
        return entityManager
                .createQuery("SELECT t FROM TestAccessCode t WHERE t.test.id = :testId AND t.candidateEmail = :email AND t.used = false", TestAccessCode.class)
                .setParameter("testId", testId)
                .setParameter("email", candidateEmail)
                .getResultList()
                .stream()
                .findFirst();
    }
}