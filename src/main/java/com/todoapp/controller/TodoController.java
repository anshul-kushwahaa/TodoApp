package com.todoapp.controller;

import com.todoapp.model.Todo;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
        todo.setId(1L);
        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }
}