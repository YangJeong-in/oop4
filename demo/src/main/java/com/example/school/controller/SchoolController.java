package com.example.school.controller;

import com.example.school.entity.School;
import com.example.school.repository.SchoolRepository;
import com.example.school.repository.StudentRepository;
import com.example.school.repository.TeacherRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schools")
public class SchoolController {
    private final SchoolRepository schoolRepo;
    private final StudentRepository studentRepo;
    private final TeacherRepository teacherRepo;

    public SchoolController(SchoolRepository schoolRepo, StudentRepository studentRepo, TeacherRepository teacherRepo) {
        this.schoolRepo = schoolRepo;
        this.studentRepo = studentRepo;
        this.teacherRepo = teacherRepo;
    }

    @GetMapping
    public List<School> list() { return schoolRepo.findAll(); }

    @GetMapping("/{id}")
    public School get(@PathVariable Long id) {
        return schoolRepo.findById(id).orElseThrow();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public School create(@RequestBody School s) {
        s.setId(null);
        return schoolRepo.save(s);
    }

    @PutMapping("/{id}")
    public School update(@PathVariable Long id, @RequestBody School s) {
        School existing = schoolRepo.findById(id).orElseThrow();
        existing.setName(s.getName());
        existing.setAddress(s.getAddress());
        existing.setCity(s.getCity());
        return schoolRepo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        schoolRepo.deleteById(id);
    }

    @GetMapping("/{id}/students")
    public Object students(@PathVariable Long id) {
        return studentRepo.findBySchoolId(id);
    }

    @GetMapping("/{id}/teachers")
    public Object teachers(@PathVariable Long id) {
        return teacherRepo.findBySchoolId(id);
    }
}
