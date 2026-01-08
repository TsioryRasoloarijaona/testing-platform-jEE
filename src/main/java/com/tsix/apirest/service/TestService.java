package com.tsix.apirest.service;

import com.tsix.apirest.dto.TestRequestDTO;
import com.tsix.apirest.dto.TestResponseDTO;
import com.tsix.apirest.entity.*;
import com.tsix.apirest.exceptions.userExceptions.BadRequestException;
import com.tsix.apirest.repository.AdminAccountRepo;
import com.tsix.apirest.repository.OpenAnswerRepo;
import com.tsix.apirest.repository.QuestionRepo;
import com.tsix.apirest.repository.QuestionTypesRepo;
import com.tsix.apirest.repository.TestRepo;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.Set;

@Stateless
public class TestService {
    @Inject
    private QuestionRepo questionRepo;
    @Inject
    private QuestionTypesRepo questionTypesRepo;
    @Inject
    private OpenAnswerRepo openAnswerRepo ;
    @Inject
    private TestRepo testRepo;
    @Inject
    private AdminAccountRepo adminAccountRepo;

    public String insertQuestionAnswer(Question question){
        String questionType = questionTypesRepo
                .findById(QuestionTypes.class, question
                        .getTypes()
                        .getId())
                .orElseThrow()
                .getType();
        if(checkAnswer(question, questionType)){
            question.getAnswers().forEach(answer -> answer.setQuestion(question));
            questionRepo.save(question);
            return "Question with id " + question.getId() + " saved successfully." ;
        } else if (checkOpenAnswer(question, questionType)) {
            OpenAnswer openAnswer = question.getOpenAnswers();
            question.getOpenAnswers().getKeyWords().forEach(keyWords -> keyWords.setOpenAnswer(openAnswer));
            openAnswer.setQuestion(question);
            Question q = questionRepo.save(question);
            return "Question with id " + q.getId() + " and its open answer saved successfully." ;
        }
       throw new BadRequestException("Invalid answers for question type: " + questionType) ;
    }

    private boolean checkAnswer(Question question , String questionType) {
        if (question.getAnswers() == null) {
            return false;
        }

        if (questionType.equalsIgnoreCase("qcm")) {
            return question.getAnswers()
                    .stream()
                    .anyMatch(Answer::isCorrect);
        } else if (questionType.equals("true or false")) {
            return question.getAnswers()
                    .stream()
                    .anyMatch(a -> a.isCorrect() && "true".equalsIgnoreCase(a.getLabel()))
                    && question.getAnswers().size() == 2;
        }
        return false;
    }

    private boolean checkOpenAnswer(Question question , String questionType ){
        if (question.getOpenAnswers() == null){
            return false ;
        } else if (questionType.equalsIgnoreCase("open question")) {
            OpenAnswer openAnswer = question.getOpenAnswers();
            return !openAnswer.getKeyWords().isEmpty();
        }
        return false ;
    }

    @Transactional
    public TestResponseDTO createTest(TestRequestDTO requestDTO, long adminId) {
        // Validate input
        if (requestDTO.getTitle() == null || requestDTO.getTitle().trim().isEmpty()) {
            throw new BadRequestException("Test title is required");
        }
        if (requestDTO.getDurationMinutes() <= 0) {
            throw new BadRequestException("Duration must be greater than 0");
        }

        // Find admin account
        AdminAccount adminAccount = adminAccountRepo.findById(AdminAccount.class, adminId)
                .orElseThrow(() -> new BadRequestException("Admin account not found"));

        // Create Test entity
        Test test = new Test();
        test.setName(requestDTO.getTitle());
        test.setDescription(requestDTO.getDescription());
        test.setDurationMinute(requestDTO.getDurationMinutes());
        test.setIsActive(false);
        test.setIsPublic(false);
        test.setCreatedAt(LocalDateTime.now());
        test.setAdminAccount(adminAccount);
        test.setEnterprise(adminAccount.getEnterprise());

        // Persist the test
        Test savedTest = testRepo.save(test);

        // Map to response DTO
        return mapToResponseDTO(savedTest);
    }

    private TestResponseDTO mapToResponseDTO(Test test) {
        return new TestResponseDTO(
                test.getId(),
                test.getName(),
                test.getDescription(),
                test.getDurationMinute(),
                test.getIsActive(),
                test.getCreatedAt()
        );
    }

}
