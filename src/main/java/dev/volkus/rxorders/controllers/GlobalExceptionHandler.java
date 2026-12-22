package dev.volkus.rxorders.controllers;

import dev.volkus.rxorders.api.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Vladimir Kazakov
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorResponse> apiExceptionHandler(ApiException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(OrderNotExistException.class)
    public ResponseEntity<ErrorResponse> orderNotExistExceptionHandler(OrderNotExistException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(ProductExistsException.class)
    public ResponseEntity<ErrorResponse> productExistsExceptionHandler(ProductExistsException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
    }
    @ExceptionHandler(ProductNotExistsException.class)
    public ResponseEntity<ErrorResponse> productNotExistsExceptionHandler(ProductNotExistsException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
    }
    @ExceptionHandler(UserExistsException.class)
    public ResponseEntity<ErrorResponse> userExistsExceptionHandler(UserExistsException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(UserNotExistsException.class)
    public ResponseEntity<ErrorResponse> userNotExistsExceptionHandler(UserNotExistsException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(UserRoleNotExistException.class)
    public ResponseEntity<ErrorResponse> userRoleNotExistsExceptionHandler(UserRoleNotExistException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(UserNotCreatedException.class)
    public ResponseEntity<ErrorResponse> userNotCreatedExceptionHandler(UserNotCreatedException ex) {
        return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> unknownExceptionHandler(Exception ex) {
        System.out.println(ex.getMessage());
        return ResponseEntity.internalServerError().body(new ErrorResponse(ex.getMessage()));
    }

}
