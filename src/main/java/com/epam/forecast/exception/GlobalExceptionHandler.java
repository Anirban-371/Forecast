package com.epam.forecast.exception;

import dev.langchain4j.exception.HttpException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleException(IllegalArgumentException e) {
        return createProblemDetail(e, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpException.class)
    public ProblemDetail handleException(HttpException e) {
        return createProblemDetail(e, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private ProblemDetail createProblemDetail(Exception ex, HttpStatus httpStatus) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(httpStatus.value());
        problemDetail.setDetail(ex.getMessage());
        return problemDetail;
    }
}


