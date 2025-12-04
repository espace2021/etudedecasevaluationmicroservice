package org.ms.schoolservice.controllers;

import org.ms.schoolservice.entities.School;
import org.ms.schoolservice.services.SchoolServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RequestMapping(value = "/school")
@RestController
public class SchoolController {
    @Autowired
    private SchoolServices schoolServices;

    @PostMapping
    public School addSchool(@RequestBody School school){
        return schoolServices.addSchool(school);
    }
    @GetMapping
    public List<School> fetchSchools(){
        return  schoolServices.fetchSchools();
    }
    @GetMapping("/{id}")
    public School fetchSchoolById(@PathVariable int id){
        return schoolServices.fetchSchoolById(id);
    }
}


