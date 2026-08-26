package com.QuizApp.Quiz_Service.Controller;

import com.QuizApp.Quiz_Service.Dto.QuizQuestionsDto;
import com.QuizApp.Quiz_Service.Dto.QuizSubmitRequestDto;
import com.QuizApp.Quiz_Service.Service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title) {

        return new ResponseEntity<>(quizService.createQuiz(category,numQ,title), HttpStatus.OK);
    }

    @GetMapping("/getQuiz/{id}")
    public ResponseEntity<List<QuizQuestionsDto>> getQuiz(@PathVariable Integer id) {

        return new ResponseEntity<>(quizService.getQuiz(id),HttpStatus.OK);
    }

    @PostMapping("/submitQuiz/{id}")
    public ResponseEntity<String> submitQuiz(@PathVariable Integer id, @RequestBody List<QuizSubmitRequestDto> submitRequestDto) {

        Integer result = quizService.calculateQuizScore(id,submitRequestDto);

        return new ResponseEntity<>("Quiz Score: "+result,HttpStatus.OK);
    }
}
