package org.ms.studentservice.services;

import org.ms.studentservice.entities.Student;
import org.ms.studentservice.clients.SchoolServiceFeignClient;
import org.ms.studentservice.models.School;
import org.ms.studentservice.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServices {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SchoolServiceFeignClient schoolClient;

    // --- CRUD Students ---
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(String id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id " + id));
    }

    public Student createStudent(Student student) {
        // Vérifier que l'école existe via le service Feign
        try {
            School school = schoolClient.getSchoolById(student.getSchoolId());
            if (school == null) {
                throw new RuntimeException("Cannot create student: School with id " + student.getSchoolId() + " does not exist.");
            }
        } catch (feign.FeignException.NotFound e) {
            // Si Feign renvoie 404, l'école n'existe pas
            throw new RuntimeException("Cannot create student: School with id " + student.getSchoolId() + " does not exist.");
        }

        // Sauvegarder l'étudiant si l'école existe
        return studentRepository.save(student);
    }


    public Student updateStudent(String id, Student student) {
        Student existing = getStudentById(id);
        existing.setName(student.getName());
        existing.setAge(student.getAge());
        existing.setGender(student.getGender());
        existing.setSchoolId(student.getSchoolId());
        return studentRepository.save(existing);
    }

    public void deleteStudent(String id) {
        studentRepository.deleteById(id);
    }

    public List<Student> getStudentsBySchoolId(Long schoolId) {
        return studentRepository.findBySchoolId(schoolId);
    }

    // --- Feign Integration ---
    public StudentWithSchool getStudentWithSchool(String id) {
        Student student = getStudentById(id);
        School school = schoolClient.getSchoolById(student.getSchoolId());
        return new StudentWithSchool(student, school);
    }

    // DTO interne pour combiner Student + School
    public record StudentWithSchool(Student student, School school) {}
}
