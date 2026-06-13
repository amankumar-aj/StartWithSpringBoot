package com.jhaman.myFirstProject;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;

@RestControllerAdvice
public class GlobalExceptionHandler {
//VALIDATION ERROR HANDLE
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex){

        ErrorResponse error = new ErrorResponse(
                400,
                "Bad Request",
                "Validation failed"
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

//GENERAL ERROR (500)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex){

        ErrorResponse error = new ErrorResponse(
                500,
                "Internal Server Error",
                "Something went wrong"
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

//CUSTOM
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntime(RuntimeException ex){

        ErrorResponse error = new ErrorResponse(
                404,
                "Not Found",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

//404 NOT FOUND
    @ExceptionHandler(org.springframework.web.servlet.NoHandlerFoundException.class)
    public ResponseEntity<ErrorResponse> handle404(Exception ex){

        ErrorResponse error = new ErrorResponse(
                404,
                "Not Found",
                "API endpoint not found"
        );

        return ResponseEntity.status(404).body(error);
}

}