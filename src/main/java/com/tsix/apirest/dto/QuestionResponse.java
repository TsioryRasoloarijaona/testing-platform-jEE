package com.tsix.apirest.dto;

import com.tsix.apirest.entity.enterprise.Enterprise;
import com.tsix.apirest.entity.test.Answer;
import com.tsix.apirest.entity.test.OpenAnswer;
import com.tsix.apirest.entity.test.QuestionTypes;
import com.tsix.apirest.entity.test.TestQuestions;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
@AllArgsConstructor
@Getter
@Setter
public class QuestionResponse{
    private int id ;
    private String label ;
    private String hint ;
    private String types ;
    private double points ;
    private Set<AnswerResponse> answers ;
    private OpenAnswerResponse openAnswers ;
}
