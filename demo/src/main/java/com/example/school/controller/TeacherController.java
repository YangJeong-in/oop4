package com.example.school.controller;

import com.example.school.dto.CreateTeacherRequest;
import com.example.school.entity.School;
import com.example.school.entity.Teacher;
import com.example.school.repository.SchoolRepository;
import com.example.school.repository.TeacherRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {
    private final TeacherRepository teacherRepo;
    private final SchoolRepository schoolRepo;

    public TeacherController(TeacherRepository teacherRepo, SchoolRepository schoolRepo) {
        this.teacherRepo = teacherRepo;
        this.schoolRepo = schoolRepo;
    }

    @GetMapping
    public List<Teacher> list() { return teacherRepo.findAll(); }

    @GetMapping("/{id}")
    public Teacher get(@PathVariable Long id) { return teacherRepo.findById(id).orElseThrow(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Teacher create(@RequestBody CreateTeacherRequest req) {
        School school = schoolRepo.findById(req.schoolId).orElseThrow();
        Teacher t = new Teacher();
        t.setFullName(req.fullName);
        t.setEmail(req.email);
        t.setSubject(req.subject);
        t.setSchool(school);
        return teacherRepo.save(t);
    }

    @PutMapping("/{id}")
    public Teacher update(@PathVariable Long id, @RequestBody CreateTeacherRequest req) {
        Teacher t = teacherRepo.findById(id).orElseThrow();
        School school = schoolRepo.findById(req.schoolId).orElseThrow();
        t.setFullName(req.fullName);
        t.setEmail(req.email);
        t.setSubject(req.subject);
        t.setSchool(school);
        return teacherRepo.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        teacherRepo.deleteById(id);
    }
}
