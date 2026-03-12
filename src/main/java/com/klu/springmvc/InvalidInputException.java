package com.klu.springmvc;

public class InvalidInputException extends RuntimeException {

    public InvalidInputException(String message){
        super(message);
    }
}