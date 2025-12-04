package org.ms.studentservice.repositories;

import org.ms.studentservice.entities.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {
    List<Student> findBySchoolId(Long schoolId);
}
