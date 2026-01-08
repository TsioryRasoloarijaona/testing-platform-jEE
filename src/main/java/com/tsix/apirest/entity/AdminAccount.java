package com.tsix.apirest.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class AdminAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long id ;

    @Column(unique = true , nullable = false)
    private String username ;

    @Column(nullable = false)
    private String password ;

    @ManyToOne
    @JoinColumn(name = "enterprise_id")
    private Enterprise enterprise ;

    public AdminAccount(long id, String username, String password , Enterprise enterprise) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.enterprise = enterprise;
    }

    public  AdminAccount(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public AdminAccount(String username , String password , Enterprise enterprise) {
        this.username = username;
        this.password = password;
        this.enterprise = enterprise;
    }

    public AdminAccount() {}

    public long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword(){return password;}

    public UUID getEnterpriseId() {
        return enterprise.getId();
    }

    public Enterprise getEnterprise() {
        return enterprise;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
