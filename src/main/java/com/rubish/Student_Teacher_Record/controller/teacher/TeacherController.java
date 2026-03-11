package com.rubish.Student_Teacher_Record.controller.teacher;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/teacher")

public class TeacherController {

    @GetMapping
    public String openTeacherPage() {
        return "teacher/teacherhome";
    }

}
