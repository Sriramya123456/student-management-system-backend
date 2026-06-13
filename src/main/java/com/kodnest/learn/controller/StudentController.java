package com.kodnest.learn.controller;


import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.data.domain.Page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.kodnest.learn.entity.Student;
import com.kodnest.learn.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {
	    @Autowired
	    private StudentService service;

	    @PostMapping
	    public Student addStudent(@RequestBody Student student) {
	        return service.addStudent(student);
	    }

	    @GetMapping
	    public List<Student> getAllStudents() {
	        return service.getAllStudents();
	    }
	    @GetMapping("/{id}")
	    public Student getStudentById(@PathVariable Long id) {
	        return service.getStudentById(id);
	    }
	    
	    @PutMapping("/{id}")
	    public Student updateStudent(
	            @PathVariable Long id,
	            @RequestBody Student student) {

	        return service.updateStudent(id, student);
	    }
	    
	    @DeleteMapping("/{id}")
	    public String deleteStudent(@PathVariable Long id) {

	        return service.deleteStudent(id);
	    }
	    @GetMapping("/search")
	    public List<Student> searchStudents(
	            @RequestParam String name) {

	        return service.searchStudents(name);
	    }
	    @GetMapping("/pagination")
	    public Page<Student> getStudentsWithPagination(
	            @RequestParam int page,
	            @RequestParam int size) {

	        return service.getStudentsWithPagination(
	                page,
	                size);
	    }
	}
