package com.example.PercentageCalculator.controller;

import com.example.PercentageCalculator.model.StudentRequestDTO;
import com.example.PercentageCalculator.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/api/calculate")
    @ResponseBody
    public double calculate(@RequestBody StudentRequestDTO dto) {
        return studentService.saveStudentAndResult(dto);
    }
}
