package com.QuizApp.Quiz_Service.Service;


import com.QuizApp.Quiz_Service.Dto.QuizQuestionsDto;
import com.QuizApp.Quiz_Service.Dto.QuizSubmitRequestDto;
import com.QuizApp.Quiz_Service.Entity.Quiz;
import com.QuizApp.Quiz_Service.Exception.ResourceNotFoundException;
import com.QuizApp.Quiz_Service.Feign.QuizInterface;
import com.QuizApp.Quiz_Service.Repository.QuizRepo;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepo quizRepo;
    private final QuizInterface quizInterface;

    public String createQuiz(String category, int numQ, String title) {

        List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQ).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizRepo.save(quiz);

        return "Quiz created successfully";
    }

    public List<QuizQuestionsDto> getQuiz(Integer id) {
        Quiz quiz = quizRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found with id: "+id));
        List<Integer> questionIds = quiz.getQuestionIds();
        List<QuizQuestionsDto> questionsForUser = quizInterface.getQuestionFromId(questionIds).getBody();

        return questionsForUser;
    }

    public Integer calculateQuizScore(Integer id, List<QuizSubmitRequestDto> submitRequestDto) {
        return quizInterface.getScore(submitRequestDto).getBody();
    }
}
