package com.priyankasutar.assignment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
class TodoController {
    private List<Todo> todos = new ArrayList<>();
    private int nextId = 1;

    @GetMapping
    public List<Todo> getAllTodos() {
        return todos;
    }

    @PostMapping
    public Todo createTodo(@RequestBody Todo todo) {
        todo.setId(nextId++);
        todo.setCompleted(false);
        todos.add(todo);
        return todo;
    }

    @GetMapping("/{id}")
    public Todo getTodo(@PathVariable int id) {
        return todos.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }

    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable int id, @RequestBody Todo updatedTodo) {
        for (Todo todo : todos) {
            if (todo.getId() == id) {
                todo.setTitle(updatedTodo.getTitle());
                todo.setCompleted(updatedTodo.isCompleted());
                return todo;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable int id) {
        todos.removeIf(t -> t.getId() == id);
    }
}

class Todo {
    private int id;
    private String title;
    private boolean completed;

    public Todo() {}
    public Todo(String title) {
        this.title = title;
        this.completed = false;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
