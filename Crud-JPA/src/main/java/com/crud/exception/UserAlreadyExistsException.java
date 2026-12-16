package com.crud.exception;

public class UserAlreadyExistsException extends  RuntimeException {

    public UserAlreadyExistsException(String message) {
        //For example, if saving fails due to duplicate email or validation error:
        super(message);
    }
}
