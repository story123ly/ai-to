// src/main/java/com/example/aitodo/service/TodoCacheService.java
package com.example.aitodo.service;

import com.example.aitodo.model.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class TodoCacheService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String TODO_CACHE_KEY = "all_todos";
    private static final long CACHE_EXPIRE_SECONDS = 300; // 5分钟

    public List<Todo> getFromCache() {
        return (List<Todo>) redisTemplate.opsForValue().get(TODO_CACHE_KEY);
    }

    public void setCache(List<Todo> todos) {
        redisTemplate.opsForValue().set(TODO_CACHE_KEY, todos, CACHE_EXPIRE_SECONDS, TimeUnit.SECONDS);
    }

    public void clearCache() {
        redisTemplate.delete(TODO_CACHE_KEY);
    }
}