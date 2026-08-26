package com.QuizApp.Question_Service.Controller;


import com.QuizApp.Question_Service.Dto.QuizQuestionsDto;
import com.QuizApp.Question_Service.Dto.QuizSubmitRequestDto;
import com.QuizApp.Question_Service.Entity.Question;
import com.QuizApp.Question_Service.Service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    private final Environment environment;

    @GetMapping("/allQuestions")
    public ResponseEntity<List<Question>> getQuestion() {
        List<Question> questions = questionService.getAllQuestions();
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category) {
        List<Question> questions = questionService.getQuestionsByCategory(category);
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    @PostMapping("/addQuestion")
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
        Question ques = questionService.addQuestion(question);
        return new ResponseEntity<>(ques, HttpStatus.CREATED);
    }

    @DeleteMapping("/deleteQuestion/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Integer id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/updateQuestion/{id}")
    public ResponseEntity<Question> updateQuestion(@RequestBody Question question, @PathVariable Integer id) {
        Question ques = questionService.updateQuestion(question,id);
        return new ResponseEntity<>(ques, HttpStatus.ACCEPTED);
    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String category, @RequestParam Integer numQ) {
        return new ResponseEntity<>(questionService.getQuestionsForQuiz(category,numQ), HttpStatus.OK);
    }

    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuizQuestionsDto>> getQuestionFromId(@RequestBody List<Integer> questionIds) {
        System.out.println(environment.getProperty("local.server.port"));
        return new ResponseEntity<>(questionService.getQuestionFromId(questionIds),HttpStatus.OK);
    }

    @PostMapping("/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<QuizSubmitRequestDto> response) {
        return new ResponseEntity<>(questionService.getScore(response),HttpStatus.OK);
    }

}
