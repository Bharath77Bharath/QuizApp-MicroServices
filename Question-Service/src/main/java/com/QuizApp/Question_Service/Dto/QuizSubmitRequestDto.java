package com.QuizApp.Question_Service.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QuizSubmitRequestDto {
    private final Integer id;
    private final String response;
}
