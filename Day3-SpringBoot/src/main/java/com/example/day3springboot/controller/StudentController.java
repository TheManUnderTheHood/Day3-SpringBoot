package com.example.day3springboot.controller;

import com.example.day3springboot.dto.StudentRequestDto;
import com.example.day3springboot.dto.StudentResponseDto;
import com.example.day3springboot.model.StudentModel;
import com.example.day3springboot.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service = service;
    }
    @PostMapping("/add-student")
    public StudentResponseDto addStudent(@Valid @RequestBody StudentRequestDto student){
        return service.addStudent(student);
    }
    @GetMapping("/students")
    public List<StudentResponseDto> getStudents(){
        return service.getStudents();
    }

    @GetMapping("/student/{id}")
    public StudentModel getStudent(@PathVariable String id){
        return service.getStudent(id);
    }

    @DeleteMapping("/student/{id}")
    public void deleteModel(@PathVariable String id){
        service.deleteModel(id);
    }

    @PutMapping("/update/{id}")
    public StudentResponseDto updateStudent(@PathVariable String id, @Valid @RequestBody StudentRequestDto student){
        return service.updateStudent(id,student);

    }

}