package com.app.abhi.service;

import java.util.List;

import com.app.abhi.entity.Todo;

public interface ITodorService 
{
	public Todo saveTodo(Todo todo);
	
	public List<Todo> getAllTodo();
	
	public Todo getById(int id);
	
	public void updateTodo(Todo todo);
	
	public void deleteTodo(int id);
}
