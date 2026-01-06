package com.tsix.apirest.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class AnswerResponse {
    private int id ;
    private String label ;
    private boolean isCorrect ;
}
