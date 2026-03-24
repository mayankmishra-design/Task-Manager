package com.example.Task_Manager.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task_Manager.TokenUtil;
import com.example.Task_Manager.model.Task;
import com.example.Task_Manager.model.User;
import com.example.Task_Manager.repository.TaskRepository;
import com.example.Task_Manager.repository.User1Repository;


@RestController
@RequestMapping("/tasks")
public class TaskController {
	@Autowired
	private TokenUtil tokenutil;
	
	@Autowired
	private TaskRepository repo;
	@Autowired
	private User1Repository userRepo;
	
	@GetMapping("/admin")
	public Object getAllTasks(@RequestHeader("Authorization")String token) {
		String username=tokenutil.validateToken(token);
		if(username==null) {
			return "Unauthorized";
		}
		User user=userRepo.findByUsername(username);
		if(!user.getRole().equals("ADMIN")) {
			return "Access Denied";
		}
		return repo.findAll();
	}
	
	@PostMapping
	public Object createNode(@RequestBody Task task,@RequestHeader("Authorization") String token) {
		String username=tokenutil.validateToken(token);
		System.out.println("Received token: " + token);
	    System.out.println("Validated username: " + username);

		if(username==null) {
			return "Unauthorized";
		}
		task.setUsername(username);
		
		System.out.println("Received token: " + token);
		return repo.save(task);
	
		
	}
	
	@GetMapping
	public Object getNotes(@RequestHeader("Authorization")String token) {
		String username=tokenutil.validateToken(token);
		if(username==null) {
			return "Unauthorized";
		}
		return repo.findByUsername(username);
	}
	
}