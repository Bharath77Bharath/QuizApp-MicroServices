package com.QuizApp.Question_Service.Service;


import com.QuizApp.Question_Service.Dto.QuizQuestionsDto;
import com.QuizApp.Question_Service.Dto.QuizSubmitRequestDto;
import com.QuizApp.Question_Service.Entity.Question;
import com.QuizApp.Question_Service.Exception.ResourceNotFoundException;
import com.QuizApp.Question_Service.Repository.QuestionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepo questionRepo;

    public List<Question> getAllQuestions() {
        return questionRepo.findAll();
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questionRepo.findByCategory(category);
    }

    public Question addQuestion(Question question) {
        return questionRepo.save(question);
    }

    public void deleteQuestion(Integer id) {
        if(!questionRepo.existsById(id)) {
            throw new ResourceNotFoundException("Question not found with id: "+id);
        }
        questionRepo.deleteById(id);
    }

    public Question updateQuestion(Question question, Integer id) {
        Question existingQuestion = questionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: "+id));

        existingQuestion.setQuestionTitle(question.getQuestionTitle());
        existingQuestion.setCategory(question.getCategory());
        existingQuestion.setDifficultyLevel(question.getDifficultyLevel());
        existingQuestion.setOption1(question.getOption1());
        existingQuestion.setOption2(question.getOption2());
        existingQuestion.setOption3(question.getOption3());
        existingQuestion.setOption4(question.getOption4());
        existingQuestion.setRightAnswer(question.getRightAnswer());

        return questionRepo.save(existingQuestion);
    }

    public List<Integer> getQuestionsForQuiz(String category, Integer numQ) {
        List<Integer> questions = questionRepo.findRandomQuestionsByCategory(category,numQ);
        return questions;
    }

    public List<QuizQuestionsDto> getQuestionFromId(List<Integer> questionIds) {
        List<QuizQuestionsDto> quizQuestionsDtoList = new ArrayList<>();
        List<Question> questions = new ArrayList<>();

        for(Integer id : questionIds) {
            questions.add(questionRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Question not found with id: "+id)));
        }

        for(Question question : questions) {
            QuizQuestionsDto quizQuestionsDto = new QuizQuestionsDto();
            quizQuestionsDto.setId(question.getId());
            quizQuestionsDto.setQuestionTitle(question.getQuestionTitle());
            quizQuestionsDto.setOption1(question.getOption1());
            quizQuestionsDto.setOption2(question.getOption2());
            quizQuestionsDto.setOption3(question.getOption3());
            quizQuestionsDto.setOption4(question.getOption4());

            quizQuestionsDtoList.add(quizQuestionsDto);
        }

        return quizQuestionsDtoList;
    }

    public Integer getScore(List<QuizSubmitRequestDto> response) {

        Integer result = 0;
        for(QuizSubmitRequestDto submitRequestDto : response) {
            Question question = questionRepo.findById(submitRequestDto.getId()).get();
            if(submitRequestDto.getResponse().equals(question.getRightAnswer())) result++;
        }

        return result;
    }
}
