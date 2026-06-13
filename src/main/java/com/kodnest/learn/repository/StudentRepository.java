package com.kodnest.learn.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodnest.learn.entity.Student;

public interface StudentRepository  extends JpaRepository<Student, Long>{

	  List<Student> findByNameContainingIgnoreCase(String name);
}
