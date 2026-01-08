package com.tsix.apirest.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Test {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id ;

    @ManyToOne
    @JoinColumn(name = "enterprise_id")
    private Enterprise enterprise ;

    @ManyToOne
    @JoinColumn(name = "admin_account_id")
    private AdminAccount adminAccount ;

    @Column(nullable = false)
    private String name ;

    private String description ;

    @Column(nullable = false)
    private int durationMinute ;

    @Column(nullable = false)
    private Boolean isActive ;

    private Boolean isPublic ;

    @Column(nullable = false)
    private LocalDateTime createdAt ;

    @OneToMany(mappedBy = "test")
    private Set<TestQuestions> testQuestions ;
}
