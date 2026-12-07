package com.example.gradesubmission;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GradeController {

    List<Grade> studentGrades = Arrays.asList(
    new Grade("Alex", "Miller", "Math", "92", "A"),
    new Grade("Jamie", "Chen", "History", "85", "B"),
    new Grade("Sam", "Patel", "Biology", "78", "C"),
    new Grade("Taylor", "Brown", "English", "95", "A"),
    new Grade("Morgan", "Lee", "Physics", "88", "F")
    );

    @GetMapping("/grades")
    public String getGrades(Model model) {
        model.addAttribute("grades", studentGrades);
        return "grades";
    }
}
