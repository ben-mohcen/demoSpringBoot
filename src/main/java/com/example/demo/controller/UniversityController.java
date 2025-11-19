package com.example.demo.controller;

import com.example.demo.model.University;
import com.example.demo.repository.UniversityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/university")
public class UniversityController {

    @Autowired
    private UniversityRepository universityRepository;

    @PostMapping("/add")
    public String add(@RequestBody University university) {
        universityRepository.save(university);
        return "New university is added";
    }

    @GetMapping("/getAll")
    public List<University> getAllUniversities() {
        return universityRepository.findAll();
    }
}
