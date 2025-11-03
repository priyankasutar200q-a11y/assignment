package com.example.todoapi.service;

import com.example.todoapi.model.Todo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class TodoService {
    private final String TODOS_FILE = "todos.json";
    private final ObjectMapper objectMapper;
    
    public TodoService() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }
    
    public List<Todo> getAllTodos() {
        try {
            File file = new File(TODOS_FILE);
            if (!file.exists()) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(file, new TypeReference<List<Todo>>(){});
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
    
    public Todo createTodo(Todo todo) {
        List<Todo> todos = getAllTodos();
        todo.setId(UUID.randomUUID().toString());
        todo.setCreatedAt(LocalDateTime.now());
        todo.setUpdatedAt(LocalDateTime.now());
        if (!todo.isCompleted()) {
            todo.setCompleted(false);
        }
        todos.add(todo);
        saveTodos(todos);
        return todo;
    }
    
    public Todo updateTodo(String id, Todo updatedTodo) {
        List<Todo> todos = getAllTodos();
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getId().equals(id)) {
                updatedTodo.setId(id);
                updatedTodo.setCreatedAt(todos.get(i).getCreatedAt());
                updatedTodo.setUpdatedAt(LocalDateTime.now());
                todos.set(i, updatedTodo);
                saveTodos(todos);
                return updatedTodo;
            }
        }
        throw new IllegalArgumentException("Todo not found with id: " + id);
    }
    
    public void deleteTodo(String id) {
        List<Todo> todos = getAllTodos();
        boolean removed = todos.removeIf(todo -> todo.getId().equals(id));
        if (!removed) {
            throw new IllegalArgumentException("Todo not found with id: " + id);
        }
        saveTodos(todos);
    }
    
    private void saveTodos(List<Todo> todos) {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(TODOS_FILE), todos);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save todos", e);
        }
    }
}
