package org.ms.studentservice.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ms.studentservice.models.School;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "students")   // remplace @Entity
public class Student {

    @Id   // MongoDB ID — ne PAS importer jakarta.persistence.Id
    private String id;

    private String name;
    private int age;
    private String gender;

    private Long schoolId;

    // Versionning avec Mongo (optimistic locking)
    @org.springframework.data.annotation.Version
    private Integer version;
}

