package com.tsix.apirest.entity.test;

import com.tsix.apirest.entity.TestSessionStatus;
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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "candidate_email", nullable = false)
    private String emailCandidate;
    
    @Column(name = "token", nullable = false)
    private String codeSession;
    
    @Column(name = "start_time", nullable = false)
    private LocalDateTime dateCreation = LocalDateTime.now();
    
    @Column(name = "token_expires_at")
    private LocalDateTime dateExpiration;
    
    @Column(name = "token_used", nullable = false)
    private Boolean isUsed = false;
    
    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private TestSessionStatus status = TestSessionStatus.PLANNED;
    
    @Column(name = "score")
    private double score;
    
    @ManyToOne
    @JoinColumn(name = "test_id")
    private Test test;


}
