package com.emmaalmer.WebService_Uppgifter_Lektion_7.controller;

import com.emmaalmer.WebService_Uppgifter_Lektion_7.model.Student;
import com.emmaalmer.WebService_Uppgifter_Lektion_7.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class StudentController {

    @Autowired
    StudentRepository studentRepository;
    @GetMapping
    public ResponseEntity<Student> getStudent(Long id){

        Optional<Student> student = studentRepository.findStudentById(id);

        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
