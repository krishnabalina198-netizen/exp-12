package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Student;
import com.klu.repository.StudentRepository;

@RestController
public class StudentController {

@Autowired
StudentRepository repo;

@GetMapping("/students")
public List<Student> getStudents(){
return repo.findAll();
}

@PostMapping("/students")
public Student addStudent(@RequestBody Student s){
return repo.save(s);
}

}