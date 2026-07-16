package com.example.JPADemo.controller;

import com.example.JPADemo.model.Student;
import com.example.JPADemo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/get")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id){
        Student student = studentService.getStudentById(id);
        if(student == null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return new ResponseEntity<>(student,HttpStatus.OK);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<String> addStudent(@RequestBody Student student) {
        studentService.addStudent(student);
        return new ResponseEntity<>("Added",HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public String updateStudent(@RequestBody Student student){
        studentService.updateStudent(student);
        return "Updated successfully";
    }

    @DeleteMapping("/del/{id}")
    public String deleteStudent(@PathVariable int id){
        return studentService.deleteStudent(id);
    }
    @DeleteMapping("/clear")
    public String clearStudents(){
        return studentService.clearStudents();
    }

    @GetMapping("/technology/{technology}")
    public List<Student> getStudentsByTechnology(@PathVariable("technology") String tech){
        return studentService.getStudentsByTechnology(tech);
    }

    @GetMapping("/gender/{gender}")
    public List<Student> getStudentsByGender(@PathVariable String gender){
        return studentService.getStudentsByGender(gender);
    }


}
