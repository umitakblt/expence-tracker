package com.umitakbulut.expensetracker.exception;

import com.umitakbulut.expensetracker.exception.dto.ErrorDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ErrorDTO> handleGlobalException(Exception e) {
        return new ResponseEntity<>(
                new ErrorDTO("An unexpected error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR,
                        HttpStatus.INTERNAL_SERVER_ERROR.value(), "INTERNAL_ERROR"),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorDTO> handleValidationException(MethodArgumentNotValidException ex) {
        String message = "Validation failed";
        if (ex.getBindingResult().hasErrors() &&
                !ex.getBindingResult().getAllErrors().isEmpty() &&
                ex.getBindingResult().getFieldErrors().get(0) != null &&
                ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage() != null) {
            message = ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        }
        return new ResponseEntity<>(
                new ErrorDTO(message, HttpStatus.BAD_REQUEST, HttpStatus.BAD_REQUEST.value(), "VALIDATION_FAILED"),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ExpenseException.class)
    public ResponseEntity<ErrorDTO> handleExpenseException(ExpenseException ex) {
        return new ResponseEntity<>(
                new ErrorDTO(ex.getMessage(), HttpStatus.BAD_REQUEST, HttpStatus.BAD_REQUEST.value(),
                        ex.getErrorCode()),
                HttpStatus.BAD_REQUEST);
    }
}
