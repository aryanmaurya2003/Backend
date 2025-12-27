package com.project.cloudKeeper.customException;

public class UserAlreadyExistException extends RuntimeException{
    public UserAlreadyExistException (String message){
        super(message);
    }
}
