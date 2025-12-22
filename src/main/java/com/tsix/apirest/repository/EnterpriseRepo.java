package com.tsix.apirest.repository;

import com.tsix.apirest.entity.Enterprise;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;


@ApplicationScoped
public class EnterpriseRepo extends CrudRepo<Enterprise>{

    public EnterpriseRepo(EntityManager entityManager) {
        super(entityManager);
        this.entityManager = entityManager;
    }

    public EnterpriseRepo() {
        super();
    }
}
