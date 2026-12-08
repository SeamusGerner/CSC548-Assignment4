package com.example.gradesubmission;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GradeController {

    // five students: first name, last name, subject, score, grade
    List<Grade> studentGrades = Arrays.asList(
        new Grade("Emma", "Johnson", "Software Engineering", "95", "A"),
        new Grade("Liam", "Martinez", "Data Structures", "88", "B+"),
        new Grade("Olivia", "Nguyen", "Calculus II", "91", "A-"),
        new Grade("Noah", "Patel", "Database Systems", "79", "C+"),
        new Grade("Ava", "Thompson", "Operating Systems", "84", "B")
    );

    @GetMapping("/grades")
    public String getGrades(Model model) {
        model.addAttribute("grades", studentGrades);
        return "grades";
    }
}
