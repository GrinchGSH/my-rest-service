package com.example.myrestservice.model;

import lombok.Builder;
import lombok.Data;

/**
 * Исходящее сообщение (response) REST-сервиса.
 */
@Data
@Builder
public class Response {

    /** Уникальный идентификатор сообщения. */
    private String uid;

    /** Уникальный идентификатор операции. */
    private String operationUid;

    /** Время создания сообщения. */
    private String systemTime;

    /** Код результата: "success" или "failed". */
    private String code;

    /** Код ошибки: "", "UnsupportedCodeException", "ValidationException", "UnknownException". */
    private String errorCode;

    /** Сообщение об ошибке. */
    private String errorMessage;
}
