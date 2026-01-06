package com.tsix.apirest.entity.test;

import com.tsix.apirest.dto.QuestionResponse;
import com.tsix.apirest.entity.enterprise.Enterprise;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id ;

    @Column(nullable = false)
    private String label ;

    private String hint ;

    @ManyToOne
    @JoinColumn(name = "question_types_id")
    private QuestionTypes types ;

    @Column(nullable = false)
    private double points ;

    @OneToMany(
        mappedBy = "question",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
            fetch = FetchType.EAGER
    )
    private Set<Answer> answers = new HashSet<>();

    @OneToOne(
            mappedBy = "question",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )
    private OpenAnswer openAnswers ;

    @OneToMany(mappedBy = "question")
    private Set<TestQuestions> testQuestions ;

    @ManyToOne
    @JoinColumn(name = "enterprise_id")
    private Enterprise enterprise ;

}
