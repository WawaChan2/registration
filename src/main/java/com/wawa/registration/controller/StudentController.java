package com.wawa.registration.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.wawa.registration.model.Student;
import com.wawa.registration.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentController {
  private final StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  @PostMapping
  public String createStudent(@ModelAttribute("student") Student student, RedirectAttributes redirectAttributes) {
    try {
      studentService.registerStudent(student);
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
      return "redirect:/students/error";
    }

    return "redirect:/students";
  }

  @GetMapping
  public String getAllStudents(Model model) {
    List<Student> students = studentService.getAllStudents();
    model.addAttribute("students", students);
    model.addAttribute("student", new Student());
    return "students";
  }

  @GetMapping("/{id}")
  public String getStudentById(@PathVariable Long id, Model model) {
    Optional<Student> student = studentService.getStudentById(id);
    model.addAttribute("student", student.orElse(null));
    return "student-detail";
  }

  @GetMapping("/error")
  public String showError() {
    return "error";
  }
}
