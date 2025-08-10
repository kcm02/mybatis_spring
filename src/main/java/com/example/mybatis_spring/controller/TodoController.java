package com.example.mybatis_spring.controller;

import com.example.mybatis_spring.domain.Todo;
import com.example.mybatis_spring.mapper.TodoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/todos")
public class TodoController {

    private final TodoMapper todoMapper;

    @GetMapping
    public List<Todo> getAll() {
        return todoMapper.findAll();
    }

    @GetMapping("/{id}")
    public Todo getOne(@PathVariable Long id) {
        return todoMapper.findById(id);
    }

    @PostMapping
    public void create(@RequestBody Todo todo) {
        todoMapper.insert(todo);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody Todo todo) {
        todo.setId(id);
        todoMapper.update(todo);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        todoMapper.delete(id);
    }
}
