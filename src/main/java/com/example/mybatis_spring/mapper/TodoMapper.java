package com.example.mybatis_spring.mapper;

import com.example.mybatis_spring.domain.Todo;
import java.util.List;

public interface TodoMapper {
    public List<Todo> findAll();
    public Todo findById(Long id);
    public void insert(Todo todo);
    public void update(Todo todo);
    public void delete(Long id);

}
