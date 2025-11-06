package com.bhagya.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhagya.demo.model.Student;
import com.bhagya.repository.StudentRepository;
@Service
public class StudentService {
	@Autowired
private StudentRepository repository;
public List<Student> getStudents(){
	return repository.findAll();
}
public Student saveStudent(Student student){
	return repository.save(student);
}
}
