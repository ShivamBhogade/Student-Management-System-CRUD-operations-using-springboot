package com.kodnest.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.kodnest.app.entity.Students;
import com.kodnest.app.service.StudentsService;

@RestController
@RequestMapping("/api")
public class StudentsController {
	
	StudentsService service;

	public StudentsController(StudentsService service) {
		super();
		this.service = service;
	}
	
	@PostMapping("/student")
	public Students createStudent(@RequestBody Students student) {
		
		return service.createStudent(student);
		
	}
	
	@GetMapping("/students")
	public List<Students> getAllStudents() {
		return service.getAllStudents();
	}
	
	@GetMapping("/student/{id}")
	public Students getStudentById(@PathVariable int id) {
		return service.getStudentById(id);
	}
	
	@DeleteMapping("/student/{id}")
	public String deleteStudent(@PathVariable int id) {
		Students ref =service.getStudentById(id);
		if(ref!=null) {
			service.deleteStudent(ref);
			return "Student deleted Successfully";
		}
		else {
			return "Student does not exit to delete";
		}
		
	}
	
	@PutMapping("/student") 
	public Students updateStudent(@RequestBody Students ref) {
		Students existing =service.getStudentById(ref.getId());
		if(existing!=null) {
			existing.setName(ref.getName());
			existing.setEmail(ref.getEmail());
			existing.setMarks(ref.getMarks());
			return service.createStudent(existing);
		}
		
		return null;
        		
	}

}
