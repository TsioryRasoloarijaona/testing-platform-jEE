package com.tsix.apirest.entity.test;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "test_session")
@Setter
@Getter
public class TestSession {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    @Column(nullable = false)
    private String emailCandidate;
    @Column(nullable = false)
    private String codeSession ;
    private LocalDateTime dateCreation = LocalDateTime.now() ;
    private LocalDateTime dateExpiration ;
    private Boolean isUsed = false ;
    @ManyToOne
    @JoinColumn(name = "test_id")
    private Test test ;
}
