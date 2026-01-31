package com.techdevbrazil.contatosapi.exception;

import com.techdevbrazil.contatosapi.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final  String REQUEST_ID_ATR = "request-id";

    @ExceptionHandler(ContatoException.class)
    public ResponseEntity<ErrorResponseDTO> handleContatoException(
            ContatoException ex,
            HttpServletRequest request) {

        String requestId = (String) request.getAttribute(REQUEST_ID_ATR);

        ErrorResponseDTO error = new ErrorResponseDTO(
                requestId,
                ex.getMessage(),
                "Houve um erro de Negócio",
                HttpStatus.BAD_REQUEST.value(),
                request.getRequestURI()
        );

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDTO> handleHttpMessageNotReadableException(
            HttpMessageNotReadableException ex,
            HttpServletRequest request) {

        String requestId = (String) request.getAttribute(REQUEST_ID_ATR);

        ErrorResponseDTO error = new ErrorResponseDTO(
                requestId,
                "JSON inválido ou mal formatado.",
                "JSON_PARSE_ERROR",
                HttpStatus.BAD_REQUEST.value(),
                request.getRequestURI()
        );

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleException(
            Exception ex,
            HttpServletRequest request) {

        String requestId = (String) request.getAttribute(REQUEST_ID_ATR);

        ErrorResponseDTO error = new ErrorResponseDTO(
                requestId,
                "Houve um erro inesperado.",
                ex.getClass().getSimpleName(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }


}
