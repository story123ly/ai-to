// src/main/java/com/example/aitodo/service/TodoService.java
package com.example.aitodo.service;

import com.example.aitodo.model.Todo;
import com.example.aitodo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Autowired
    private TodoCacheService cacheService;

    public List<Todo> getAllTodos() {
        List<Todo> cached = cacheService.getFromCache();
        if (cached != null) {
            return cached;
        }
        List<Todo> fromDb = todoRepository.findAll();
        cacheService.setCache(fromDb);
        return fromDb;
    }

    public Todo createTodo(Todo todo) {
        Todo saved = todoRepository.save(todo);
        cacheService.clearCache(); // 清缓存
        return saved;
    }

    public void deleteById(Long id) {
        todoRepository.deleteById(id);
        cacheService.clearCache();
    }
}