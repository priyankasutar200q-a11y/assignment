package com.priyankasutar.assignment.service;

import com.priyankasutar.assignment.model.Todo;
import java.util.*;

public class TodoService {
    private List<Todo> todos = new ArrayList<>();
    private int nextId = 1;

    public TodoService() {
        // Sample data
        todos.add(new Todo("1", "Buy groceries", false));
        todos.add(new Todo("2", "Complete project", false));
    }

    public List<Todo> getAllTodos() {
        return new ArrayList<>(todos);
    }

    public Todo createTodo(Todo todo) {
        String id = String.valueOf(nextId++);
        todo.setId(id);
        todos.add(todo);
        return todo;
    }

    public Todo updateTodo(String id, Todo updatedTodo) {
        for (Todo todo : todos) {
            if (todo.getId().equals(id)) {
                todo.setTitle(updatedTodo.getTitle());
                todo.setCompleted(updatedTodo.isCompleted());
                return todo;
            }
        }
        throw new RuntimeException("Todo not found");
    }

    public void deleteTodo(String id) {
        todos.removeIf(todo -> todo.getId().equals(id));
    }
}
