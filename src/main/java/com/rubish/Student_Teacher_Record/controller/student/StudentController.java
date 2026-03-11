package com.rubish.Student_Teacher_Record.controller.student;

import com.rubish.Student_Teacher_Record.dto.StudentDto;
import com.rubish.Student_Teacher_Record.dummycreator.DummyCreator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {

    @GetMapping
    public String openStudentPage(Model model) {
        String someText = "This is java programming session !!";
        List<StudentDto> studentDtoList = DummyCreator.createDummyStudentDtoList();
        StudentDto studentDto = DummyCreator.createDummyStudentDto();
        if (model.containsAttribute("userInputData")) {
            studentDtoList.add((StudentDto) model.getAttribute("userInputData"));
        }
        model.addAttribute("someText", someText);
        model.addAttribute("studentDto", studentDto);
        model.addAttribute("studentDtoList", studentDtoList);
        return "student/studenthome";
    }

    @GetMapping("/form")
    public String openStudentFormPage(Model model) {
        if (model.containsAttribute("toBeEdited")) {
            model.addAttribute("studentDto", model.getAttribute("toBeEdited"));
        } else {
            model.addAttribute("studentDto", new StudentDto());
        }
        return "student/studentform";
    }

    @PostMapping("/save")
    public String saveStudentDto(@ModelAttribute StudentDto studentDto, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("userInputData", studentDto);
        return "redirect:/student";
    }

    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        StudentDto studentDto = DummyCreator.createDummyStudentDto();
        redirectAttributes.addFlashAttribute("toBeEdited", studentDto);
        return "redirect:/student/form";
    }

    @GetMapping("/delete")
    public String deleteStudent(@RequestParam("id") Integer id, RedirectAttributes redirectAttributes) {
        StudentDto studentDto = DummyCreator.createDummyStudentDto();
        redirectAttributes.addFlashAttribute("toBeEdited", studentDto);
        return "redirect:/student/form";
    }
}
