package com.app.abhi.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.abhi.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Integer>{

}
