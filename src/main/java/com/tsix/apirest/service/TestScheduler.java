package com.tsix.apirest.service;

import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDateTime;

@Singleton
@Startup
public class TestScheduler {

    @PersistenceContext
    private EntityManager entityManager;

    @Schedule(hour = "*", minute = "*", second = "0", persistent = false)
    public void checkAndUpdateTestSessions() {
        LocalDateTime now = LocalDateTime.now();

        entityManager.createQuery(
                "UPDATE TestSession t SET t.status = com.tsix.apirest.entity.TestStatus.ACTIVE " +
                "WHERE t.status = com.tsix.apirest.entity.TestStatus.SCHEDULED " +
                "AND t.startTime <= :now")
                .setParameter("now", now)
                .executeUpdate();

        entityManager.createQuery(
                "UPDATE TestSession t SET t.status = com.tsix.apirest.entity.TestStatus.FINISHED " +
                "WHERE t.status = com.tsix.apirest.entity.TestStatus.ACTIVE " +
                "AND t.endTime <= :now")
                .setParameter("now", now)
                .executeUpdate();
    }
}
