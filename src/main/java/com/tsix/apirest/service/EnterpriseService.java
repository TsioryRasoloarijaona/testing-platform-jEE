package com.tsix.apirest.service;

import com.tsix.apirest.entity.AdminAccount;
import com.tsix.apirest.entity.Enterprise;
import com.tsix.apirest.repository.AdminAccountRepo;
import com.tsix.apirest.repository.EnterpriseRepo;
import com.tsix.apirest.utils.Generator;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

@Stateless
public class EnterpriseService {
    @Inject
    private EnterpriseRepo repo ;
    @Inject
    private AdminAccountRepo adminAccountRepo ;
    public EnterpriseService() {}

    public AdminAccount insertEnterprise(Enterprise enterprise){
        try {
            Enterprise enterpriseSaved = repo.save(enterprise);
            AdminAccount adminAccount = Generator.accountGenerator(enterpriseSaved);
            return adminAccountRepo.save(adminAccount);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
