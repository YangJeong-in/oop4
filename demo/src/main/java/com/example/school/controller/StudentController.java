package com.example.school.controller;

import com.example.school.dto.CreateStudentRequest;
import com.example.school.entity.School;
import com.example.school.entity.Student;
import com.example.school.repository.SchoolRepository;
import com.example.school.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentRepository studentRepo;
    private final SchoolRepository schoolRepo;

    public StudentController(StudentRepository studentRepo, SchoolRepository schoolRepo) {
        this.studentRepo = studentRepo;
        this.schoolRepo = schoolRepo;
    }

    @GetMapping
    public List<Student> list() { return studentRepo.findAll(); }

    @GetMapping("/{id}")
    public Student get(@PathVariable Long id) { return studentRepo.findById(id).orElseThrow(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@RequestBody CreateStudentRequest req) {
        School school = schoolRepo.findById(req.schoolId).orElseThrow();
        Student s = new Student();
        s.setFullName(req.fullName);
        s.setEmail(req.email);
        s.setGradeLevel(req.gradeLevel);
        s.setSchool(school);
        return studentRepo.save(s);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody CreateStudentRequest req) {
        Student s = studentRepo.findById(id).orElseThrow();
        School school = schoolRepo.findById(req.schoolId).orElseThrow();
        s.setFullName(req.fullName);
        s.setEmail(req.email);
        s.setGradeLevel(req.gradeLevel);
        s.setSchool(school);
        return studentRepo.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentRepo.deleteById(id);
    }
}
