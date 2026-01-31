package com.techdevbrazil.contatosapi.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ErrorResponseDTO {

    private String requestId;
    private String message;
    private String error;
    private int status;
    private  String prath;
    private LocalDateTime timeStamp;

    public ErrorResponseDTO(String requestId, String message, String error, int status, String prath) {
        this.requestId = requestId;
        this.message = message;
        this.error = error;
        this.status = status;
        this.prath = prath;
        this.timeStamp = LocalDateTime.now();
    }
}
