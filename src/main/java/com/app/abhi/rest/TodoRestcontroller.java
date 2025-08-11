package com.app.abhi.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.abhi.entity.Todo;
import com.app.abhi.exeption.ResourceNotFoundException;
import com.app.abhi.service.ITodorService;

@RestController
@RequestMapping("/v1/api/todo")
public class TodoRestcontroller 
{

	@Autowired
	private ITodorService service;
	
	//1.save todo
	@PostMapping("/save")
	public ResponseEntity<?>saveTodo(@RequestBody Todo toto)
	{
		return new ResponseEntity<>(service.saveTodo(toto),HttpStatus.CREATED);
	}
	
	//2.Get all todo
	@GetMapping("/all")
	public ResponseEntity<List<Todo>> getAllTodo()
	{
		List<Todo> listTodo = service.getAllTodo();
		return new ResponseEntity<List<Todo>>(listTodo,HttpStatus.OK);
	}
	
	//3.Get By Id
	@GetMapping("/find/{id}")
	public ResponseEntity<Todo> getTodoById(@PathVariable("id")Integer id)
	{
		ResponseEntity<Todo> response =null;
		try 
		{
			Todo todo = service.getById(id);
			response=ResponseEntity.ok(todo);
		} 
		catch (ResourceNotFoundException e) 
		{
			
			e.printStackTrace();
			throw e;
		}
		return response;
	}
	
	//4.Update TODO
	@PutMapping("/modify")
	public ResponseEntity<String> updateTodo(@RequestBody Todo todo)
	{
		service.updateTodo(todo);
		return ResponseEntity.ok("TODO "+todo.getTodoId()+" SUCCESSFULLY UPDATED !!");
	}
	
	//5.Delete Todo
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteTodo(@PathVariable("id")Integer id)
	{
		ResponseEntity<String> response=null;
		
		try 
		{
			service.deleteTodo(id);
			response = ResponseEntity.ok("TODO "+id+" DELETED !!");
		} 
		catch (ResourceNotFoundException e) 
		{
			e.printStackTrace();
			throw e;
		}
		return response;
	}
	
}
