package com.rest.api.error;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalException {

    @ExceptionHandler(Exception.class)
    public String globalException(Exception ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(PokemonNotFound.class)
    public ResponseEntity<ErrorObject> pokemonNotFound(PokemonNotFound ex, WebRequest request) {
        ErrorObject errorObject = new ErrorObject();
        errorObject.setStatisCode(HttpStatus.NOT_FOUND.value());
        errorObject.setMessage(ex.getMessage());
        errorObject.setTimeStamp(new Date());
        return new ResponseEntity<ErrorObject>(errorObject, HttpStatus.NOT_FOUND);
    }
}
