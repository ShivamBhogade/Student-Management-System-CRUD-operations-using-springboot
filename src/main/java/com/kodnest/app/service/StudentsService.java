package com.kodnest.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kodnest.app.entity.Students;
import com.kodnest.app.repository.StudentRepository;

@Service
public class StudentsService {
	
	StudentRepository repository;

	public StudentsService(StudentRepository repository) {
		super();
		this.repository = repository;
	}

	public Students createStudent(Students student) {
		
		return repository.save(student);
	}

	public List<Students> getAllStudents() {
		
		return repository.findAll();
	}

	public Students getStudentById(int id) {
		
		return repository.findById(id).orElse(null);
	}

	public void deleteStudent(Students student) {
		 repository.delete(student);
		
	}
	
	

}
