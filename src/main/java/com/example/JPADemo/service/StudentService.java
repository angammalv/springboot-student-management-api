package com.example.JPADemo.service;

import com.example.JPADemo.model.Student;
import com.example.JPADemo.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    StudentRepo studentRepo;

    @Autowired
    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public void addStudent(Student student) {
        studentRepo.save(student);
    }

    public Student getStudentById(int id) {
        return studentRepo.findById(id).orElse(null);
    }

    public void updateStudent(Student student) {
        studentRepo.save(student);

    }

    public String deleteStudent(int id) {
        studentRepo.deleteById(id);
        return "Deleted Successfully";
    }

    public String clearStudents() {
        studentRepo.deleteAll();
        return "Cleared Students record";
    }

    public List<Student> getStudentsByTechnology(String tech) {
        return studentRepo.findByTechnology(tech);
    }

    public List<Student> getStudentsByGender(String gender) {
        return studentRepo.findByGender(gender);
    }


}
