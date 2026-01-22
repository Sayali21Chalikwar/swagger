package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentSwagger {
	
	@GetMapping
	public List<String> getStudent(){
		return List.of("Amit","Neha","Rahul");
	}
	
	@PostMapping
	public String addStudent(@RequestBody String name) {
		return "Student Added : " + name;
	}
}


