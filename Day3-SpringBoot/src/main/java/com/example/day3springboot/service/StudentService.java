package com.example.day3springboot.service;

import com.example.day3springboot.dto.StudentRequestDto;
import com.example.day3springboot.dto.StudentResponseDto;
import com.example.day3springboot.exception.StudentNotFoundException;
import com.example.day3springboot.model.StudentModel;
import com.example.day3springboot.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }
//    public StudentModel addStudent(StudentModel student){
//        return repository.save(student);
//    }
    public StudentResponseDto addStudent(StudentRequestDto dto){
        StudentModel student = new StudentModel();
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setEmail(dto.getEmail());

        StudentModel saved = repository.save(student);

        return new StudentResponseDto(saved.getId(), saved.getName(), saved.getAge(), saved.getEmail());
    }
    //Display Students
    public List<StudentResponseDto> getStudents(){
        return repository.findAll()
                .stream()
                .map(s -> new StudentResponseDto(
                        s.getId(),
                        s.getName(),
                        s.getAge(),
                        s.getEmail()
                )).toList();
    }

    public StudentModel getStudent(String id){
        return repository.findById(id).orElseThrow(()-> new RuntimeException("No student found"));
    }

    public void deleteModel(String id){
        if(!repository.existsById(id)){
            throw new StudentNotFoundException("Student not found");
        }
        repository.deleteById(id);
    }

    //update
    public StudentResponseDto updateStudent(String id,StudentRequestDto student){
        StudentModel existingStudent=repository.findById(id).orElseThrow(()-> new StudentNotFoundException("No student found"));

        existingStudent.setName(student.getName());
        existingStudent.setAge(student.getAge());
        existingStudent.setEmail(student.getEmail());

        StudentModel updated = repository.save(existingStudent);

        return new StudentResponseDto(
                updated.getId(),
                updated.getName(),
                updated.getAge(),
                updated.getEmail()
        );
    }
}