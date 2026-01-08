package com.tsix.apirest.dto.req;

import com.tsix.apirest.entity.test.Question;

import java.util.List;
import java.util.UUID;

public record TestRequest(
        String name ,
        UUID id_enterprise ,
        int id_admin ,
        int duration_minute ,
        List<Question> questions
) {
}
