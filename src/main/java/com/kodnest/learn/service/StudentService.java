package com.kodnest.learn.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kodnest.learn.entity.Student;
import com.kodnest.learn.repository.StudentRepository;

@Service
public class StudentService {

	    @Autowired
	    private StudentRepository repo;

	    public Student addStudent(Student student) {
	        return repo.save(student);
	    }

	    public List<Student> getAllStudents() {
	        return repo.findAll();
	    }
	    public Student getStudentById(Long id) {
	        return repo.findById(id).orElse(null);
	    }
	    public Student updateStudent(Long id, Student updatedStudent) {

	        Student student = repo.findById(id).orElse(null);

	        if(student != null) {
	            student.setName(updatedStudent.getName());
	            student.setEmail(updatedStudent.getEmail());
	            student.setCourse(updatedStudent.getCourse());
	            student.setPhone(updatedStudent.getPhone());

	            return repo.save(student);
	        }

	        return null;
	    }
	    public String deleteStudent(Long id) {

	        repo.deleteById(id);

	        return "Student Deleted Successfully";
	    }
	    
	    public List<Student> searchStudents(String name) {
	        return repo.findByNameContainingIgnoreCase(name);
	    }
	    public Page<Student> getStudentsWithPagination(
	            int page,
	            int size) {

	        Pageable pageable =
	                PageRequest.of(page, size);

	        return repo.findAll(pageable);
	    }
	    
	}
