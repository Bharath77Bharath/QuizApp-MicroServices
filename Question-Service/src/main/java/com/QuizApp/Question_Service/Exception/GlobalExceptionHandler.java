package com.QuizApp.Question_Service.Exception;


import com.QuizApp.Question_Service.Dto.ErrorResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorResponseDto> handleApiException(ApiException exception) {

        ErrorResponseDto responseDto = new ErrorResponseDto(
                exception.getMessage(),
                exception.getStatus().value(),
                LocalDateTime.now()
        );

        return new ResponseEntity<>(responseDto,exception.getStatus());

    }
}
