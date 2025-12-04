package org.ms.studentservice.clients;

import org.ms.studentservice.models.School;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "school-service")  // nom du microservice
public interface SchoolServiceFeignClient {

    @GetMapping("/schools")
    List<School> getSchools();

    @GetMapping("/schools/{id}")
    School getSchoolById(@PathVariable(name="id") Long id);

}

