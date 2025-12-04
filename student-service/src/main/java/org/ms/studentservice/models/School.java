package org.ms.studentservice.models;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data @NoArgsConstructor @AllArgsConstructor @ToString
public class School {
    private Long id;
    private String schoolName;
    private String location;
    private String principalName;
}

