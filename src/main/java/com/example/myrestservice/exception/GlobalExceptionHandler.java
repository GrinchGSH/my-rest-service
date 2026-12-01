package com.example.myrestservice.exception;

import com.example.myrestservice.model.Response;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Единая обработка исключений REST-сервиса: возвращает Response с кодом ошибки.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Response handleValidation(MethodArgumentNotValidException e) {
        return Response.builder()
                .code("failed")
                .errorCode("ValidationException")
                .errorMessage("Ошибка валидации")
                .build();
    }

    @ExceptionHandler(ValidationFailedException.class)
    public Response handleValidationFailed(ValidationFailedException e) {
        return Response.builder()
                .code("failed")
                .errorCode("ValidationException")
                .errorMessage("Ошибка валидации")
                .build();
    }

    @ExceptionHandler(UnsupportedCodeException.class)
    public Response handleUnsupported(UnsupportedCodeException e) {
        return Response.builder()
                .code("failed")
                .errorCode("UnsupportedCodeException")
                .errorMessage("Не поддерживаемая ошибка")
                .build();
    }

    @ExceptionHandler(Exception.class)
    public Response handleUnknown(Exception e) {
        return Response.builder()
                .code("failed")
                .errorCode("UnknownException")
                .errorMessage("Произошла непредвиденная ошибка")
                .build();
    }
}
