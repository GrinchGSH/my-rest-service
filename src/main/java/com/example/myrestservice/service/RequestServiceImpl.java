package com.example.myrestservice.service;

import com.example.myrestservice.exception.UnsupportedCodeException;
import com.example.myrestservice.model.Request;
import com.example.myrestservice.model.Response;

import org.springframework.stereotype.Service;

/**
 * Реализация сервиса обработки входящих сообщений.
 */
@Service
public class RequestServiceImpl implements RequestService {

    @Override
    public Response process(Request request) {
        if ("123".equals(request.getUid())) {
            throw new UnsupportedCodeException("Неподдерживаемый код uid = " + request.getUid());
        }

        return Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(request.getSystemTime())
                .code("success")
                .errorCode("")
                .errorMessage("")
                .build();
    }
}
