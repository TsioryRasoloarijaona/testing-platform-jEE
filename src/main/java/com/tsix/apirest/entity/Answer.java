package com.tsix.apirest.entity;

import jakarta.persistence.*;

@Entity
public class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id ;
    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question ;
    @Column(nullable = false)
    private String label ;
    @Column(nullable = false , name = "is_correct")
    private boolean isCorrect ;

    public Answer(int id, Question question, String label, boolean isCorrect) {
        this.id = id;
        this.question = question;
        this.label = label;
        this.isCorrect = isCorrect;
    }

    public Answer() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isCorrect() {
        return isCorrect;
    }

    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }
}
