package com.todoapp.exception;

public class TodoNotFoundException extends Exception {
    public TodoNotFoundException(String message){
        super(message);
    }
}
