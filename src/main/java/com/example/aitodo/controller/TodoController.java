// src/main/java/com/example/aitodo/controller/TodoController.java
package com.example.aitodo.controller;

import com.example.aitodo.model.Todo;
import com.example.aitodo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @GetMapping
    public List<Todo> getAll() {
        return todoService.getAllTodos();
    }

    @PostMapping
    public Todo create(@RequestBody Todo todo) {
        return todoService.createTodo(todo);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        todoService.deleteById(id);
    }

    // 模拟 AI 建议（重点！体现岗位匹配）
    @GetMapping("/{id}/suggest")
    public Object getSuggestion(@PathVariable Long id) {
        return new SuggestionResponse("建议在晚上8点前完成，预计耗时30分钟");
    }

    static class SuggestionResponse {
        private String suggestion;
        public SuggestionResponse(String suggestion) {
            this.suggestion = suggestion;
        }
        public String getSuggestion() { return suggestion; }
    }
}