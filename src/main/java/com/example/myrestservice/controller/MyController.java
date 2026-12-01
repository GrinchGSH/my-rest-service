package com.example.myrestservice.controller;

import com.example.myrestservice.model.Request;
import com.example.myrestservice.model.Response;
import com.example.myrestservice.service.RequestService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер REST-сервиса: принимает сообщение и возвращает ответ.
 */
@RestController
@RequestMapping("/api/v1")
public class MyController {

    private final RequestService requestService;

    public MyController(RequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping("/message")
    public Response handle(@Valid @RequestBody Request request) {
        return requestService.process(request);
    }
}
