package com.tsix.apirest.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@Data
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
}
