package com.webApp.todo.service;

import com.webApp.todo.Repository.TodoRepository;
import com.webApp.todo.model.TodoModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoItemRepository;

    public List<TodoModel> getAllTodos() {
        return todoItemRepository.findAll();
    }

    public Optional<TodoModel> getTodoById(Long id) {
        return todoItemRepository.findById(id);
    }

    public TodoModel saveTodo(TodoModel todo) {
        todo.setCreatedAt(Instant.now());
        todo.setUpdatedAt(Instant.now());
        if (todo.getIsComplete() == null) {
            todo.setIsComplete(false);
        }
        return todoItemRepository.save(todo);
    }

    public Optional<TodoModel> updateTodo(Long id, TodoModel todoDetails) {
        return todoItemRepository.findById(id).map(todo -> {
            if (todoDetails.getDescription() != null) {
                todo.setDescription(todoDetails.getDescription());
            }
            if (todoDetails.getIsComplete() != null) {
                todo.setIsComplete(todoDetails.getIsComplete());
            }
            todo.setUpdatedAt(Instant.now());
            return todoItemRepository.save(todo);
        });
    }

    public boolean deleteTodo(Long id) {
        if (todoItemRepository.existsById(id)) {
            todoItemRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<TodoModel> toggleComplete(Long id) {
        return todoItemRepository.findById(id).map(todo -> {
            todo.setIsComplete(!todo.getIsComplete());
            todo.setUpdatedAt(Instant.now());
            return todoItemRepository.save(todo);
        });
    }
}
