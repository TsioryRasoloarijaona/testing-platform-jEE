package com.tsix.apirest.repository;

import com.tsix.apirest.entity.AdminAccount;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class AdminAccountRepo extends CrudRepo<AdminAccount>{
    AdminAccountRepo(EntityManager entityManager) {
        super(entityManager);
    }

    AdminAccountRepo() {
        super();
    }
}
