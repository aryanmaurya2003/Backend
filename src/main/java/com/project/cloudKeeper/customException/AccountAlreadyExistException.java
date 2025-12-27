package com.project.cloudKeeper.customException;

public class AccountAlreadyExistException extends RuntimeException{
    public AccountAlreadyExistException(String message){super(message);}
}
