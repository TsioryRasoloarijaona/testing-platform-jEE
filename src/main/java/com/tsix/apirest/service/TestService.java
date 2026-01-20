package com.tsix.apirest.service;

import com.tsix.apirest.dto.req.TestRequest;
import com.tsix.apirest.dto.res.QuestionResponse;
import com.tsix.apirest.entity.test.*;
import com.tsix.apirest.exceptions.userExceptions.BadRequestException;
import com.tsix.apirest.mapper.QuestionMapper;
import com.tsix.apirest.mapper.TestMapper;
import com.tsix.apirest.repository.OpenAnswerRepo;
import com.tsix.apirest.repository.QuestionRepo;
import com.tsix.apirest.repository.QuestionTypesRepo;
import com.tsix.apirest.repository.TestRepo;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

@Stateless
public class TestService {
    @Inject
    private QuestionRepo questionRepo;
    @Inject
    private QuestionTypesRepo questionTypesRepo;
    @Inject
    private OpenAnswerRepo openAnswerRepo ;
    @Inject
    private QuestionMapper mapper ;
    @Inject
    private TestMapper testMapper ;
    @Inject
    private TestRepo testRepo ;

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

    public boolean checkAnswer(Question question , String questionType) {
        if (question.getAnswers() == null) {
            return false;
        }
        if (questionType.equalsIgnoreCase("qcm")) {
            return question.getAnswers()
                    .stream()
                    .anyMatch(Answer::isCorrect);
        } else if (questionType.equalsIgnoreCase("true or false")) {
            return question.getAnswers()
                    .stream()
                    .anyMatch(a -> a.isCorrect() && "true".equalsIgnoreCase(a.getLabel()))
                    && question.getAnswers().size() == 2
                    && question.getAnswers()
                    .stream()
                    .filter(answer -> answer.getLabel().equalsIgnoreCase("true"))
                    .count() == 1
                    && question.getAnswers()
                    .stream()
                    .filter(Answer::isCorrect)
                    .count() == 1;
        }
        return false;
    }

    public boolean checkOpenAnswer(Question question , String questionType ){
        if (question.getOpenAnswers() == null){
            return false ;
        } else if (questionType.equalsIgnoreCase("open question")) {
            OpenAnswer openAnswer = question.getOpenAnswers();
            return !openAnswer.getKeyWords().isEmpty();
        }
        return false ;
    }

    public List<QuestionResponse> allQuestion(){
        List<Question> questions = questionRepo.findAll(Question.class) ;
        return questions.stream()
                .map(mapper::toDto)
                .toList() ;
    }

    public List<QuestionResponse> allQuestionByEnterpriseId(UUID id){
        List<Question> questions = questionRepo.findByEnterpriseId(id) ;
        return questions.stream()
                .map(mapper::toDto)
                .toList() ;
    }

    public String insertTest(TestRequest testRequest){
        Test test = testMapper.toTest(testRequest) ;
        List<Question> questions = testRequest.getQuestions() ;
        AtomicInteger position = new AtomicInteger(1);
        questions.forEach(
                question -> {
                    test.addQuestions(question , position.get());
                    position.getAndIncrement();
                }
        );
        testRepo.save(test);
        return "Test with id " + test.getId() + " saved successfully." ;
    }

}
