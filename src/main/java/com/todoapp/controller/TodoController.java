package com.todoapp.controller;

import com.todoapp.exception.TodoNotFoundException;
import com.todoapp.model.Todo;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

// import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
        todo.setId(1L);
        // return ResponseEntity.status(HttpStatus.CREATED).body(todo);
           return ResponseEntity
            .created(URI.create("/api/todos/" + todo.getId()))
            .body(todo);
    }
    //Get API - Find Todo By ID
    @GetMapping("/{id}")
    public String getTodo(@PathVariable Long id) throws TodoNotFoundException{
        if(id != 1) throw new TodoNotFoundException("Todo Not Found");
    return "Request Todo Id" + id;
    }
}