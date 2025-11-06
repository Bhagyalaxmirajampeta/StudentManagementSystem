package com.bhagya.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhagya.demo.model.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>{

}
