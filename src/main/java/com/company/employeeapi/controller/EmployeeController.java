package com.company.employeeapi.controller;



import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/employee")
    public Map<String, Object> getEmployee() {
        return Map.of(
                "id", 101,
                "name", "John Doe",
                "department", "Engineering"
        );
    }
}
