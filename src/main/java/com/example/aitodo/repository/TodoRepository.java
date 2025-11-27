// src/main/java/com/example/aitodo/repository/TodoRepository.java
package com.example.aitodo.repository;

import com.example.aitodo.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}