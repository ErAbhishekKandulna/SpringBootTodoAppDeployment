package com.app.abhi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.abhi.entity.Todo;
import com.app.abhi.exeption.ResourceNotFoundException;
import com.app.abhi.repo.TodoRepository;

@Service
public class TodoServiceImpl implements ITodorService
{
	
	@Autowired
	private TodoRepository repo;

	@Override
	public Todo saveTodo(Todo todo) 
	{
		Todo save = repo.save(todo);
		return save;
	}

	@Override
	public List<Todo> getAllTodo() 
	{	
		List<Todo> todoList = repo.findAll();
		return todoList;
	}

	@Override
	public Todo getById(int id) 
	{
		return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("TODO WITH ID "+id+" NOT FOUND !!"));
	}

	@Override
	public void deleteTodo(int id) 
	{
		Todo todo = this.getById(id);
		repo.delete(todo);
	}

	@Override
	public void updateTodo(Todo todo) 
	{
		if(todo.getTodoId()==null || !repo.existsById(todo.getTodoId()))
		{
			throw new ResourceNotFoundException("ToDo Not Found with this id : "+todo.getTodoId());
		}
		repo.save(todo);
	}

}
