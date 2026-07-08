package com.webApp.todo.controller;

import com.webApp.todo.model.TodoModel;
import com.webApp.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/todos")
public class TodoViewController {

    @Autowired
    private TodoService todoService;

    @GetMapping
    public String listTodos(Model model) {
        model.addAttribute("todos", todoService.getAllTodos());
        model.addAttribute("newTodo", new TodoModel());
        return "index";
    }

    @PostMapping
    public String createTodo(@ModelAttribute TodoModel todo, RedirectAttributes redirectAttributes) {
        todoService.saveTodo(todo);
        redirectAttributes.addFlashAttribute("message", "Todo created successfully!");
        return "redirect:/todos";
    }

    @GetMapping("/{id}/edit")
    public String editTodoForm(@PathVariable Long id, Model model) {
        Optional<TodoModel> todo = todoService.getTodoById(id);
        if (todo.isPresent()) {
            model.addAttribute("todo", todo.get());
            return "edit";
        }
        return "redirect:/todos";
    }

    @PostMapping("/{id}/edit")
    public String updateTodo(@PathVariable Long id, @ModelAttribute TodoModel todo, RedirectAttributes redirectAttributes) {
        todoService.updateTodo(id, todo);
        redirectAttributes.addFlashAttribute("message", "Todo updated successfully!");
        return "redirect:/todos";
    }

    @GetMapping("/{id}/delete")
    public String deleteTodo(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (todoService.deleteTodo(id)) {
            redirectAttributes.addFlashAttribute("message", "Todo deleted successfully!");
        }
        return "redirect:/todos";
    }

    @GetMapping("/{id}/toggle")
    public String toggleComplete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        todoService.toggleComplete(id);
        return "redirect:/todos";
    }
}
