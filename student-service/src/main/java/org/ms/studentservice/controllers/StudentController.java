package org.ms.studentservice.controllers;

import org.ms.studentservice.entities.Student;
import org.ms.studentservice.services.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentServices studentServices;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentServices.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {
        return studentServices.getStudentById(id);
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentServices.createStudent(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable String id, @RequestBody Student student) {
        return studentServices.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable String id) {
        studentServices.deleteStudent(id);
    }

    // Liste des étudiants par école
    @GetMapping("/schools/{schoolId}")
    public List<Student> getStudentsBySchool(@PathVariable Long schoolId) {
        return studentServices.getStudentsBySchoolId(schoolId);
    }
}
