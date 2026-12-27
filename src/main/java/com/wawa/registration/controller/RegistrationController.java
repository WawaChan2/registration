package com.wawa.registration.controller;

import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.wawa.registration.model.DisplayRegistration;
import com.wawa.registration.model.Event;
import com.wawa.registration.model.Registration;
import com.wawa.registration.model.Student;
import com.wawa.registration.service.EventService;
import com.wawa.registration.service.RegistrationService;
import com.wawa.registration.service.StudentService;

@Controller
@RequestMapping("/registrations")
public class RegistrationController {
  private final StudentService studentService;
  private final EventService eventService;
  private final RegistrationService registrationService;

  public RegistrationController(StudentService studentService, EventService eventService,
      RegistrationService registrationService) {
    this.studentService = studentService;
    this.eventService = eventService;
    this.registrationService = registrationService;
  }

  @PostMapping
  public String createRegistration(@ModelAttribute("registration") Registration registration,
      RedirectAttributes redirectAttributes) {
    try {
      registrationService.addRegistrations(List.of(registration));
    } catch (Exception e) {
      if (e instanceof DuplicateKeyException)
        redirectAttributes.addFlashAttribute("errorMessage", "Student has already registerd for this event");
      else
        redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());

      return "redirect:/registrations/error";
    }

    return "redirect:/registrations";
  }

  @GetMapping
  public String getAllRegistrations(Model model) {
    List<Student> students = studentService.getAllStudents();
    List<Event> events = eventService.getAllEvents();
    List<DisplayRegistration> registrations = registrationService.getAllRegistrations();
    model.addAttribute("students", students);
    model.addAttribute("events", events);
    model.addAttribute("registrations", registrations);
    model.addAttribute("registration", new Registration());
    return "registrations";
  }

  @GetMapping(params = "studentId")
  public String getRegistrationByStudentId(@RequestParam(name = "studentId") Long studentId, Model model) {
    List<Student> students = studentService.getAllStudents();
    List<Event> events = eventService.getAllEvents();
    List<DisplayRegistration> registrations = registrationService.getRegistrationsByStudentId(studentId);
    model.addAttribute("students", students);
    model.addAttribute("events", events);
    model.addAttribute("registrations", registrations);
    model.addAttribute("registration", new Registration());
    return "registrations";
  }

  @GetMapping(params = "eventId")
  public String getRegistrationByEventId(@RequestParam(name = "eventId") Long eventId, Model model) {
    List<Student> students = studentService.getAllStudents();
    List<Event> events = eventService.getAllEvents();
    List<DisplayRegistration> registrations = registrationService.getRegistrationsByEventId(eventId);
    model.addAttribute("students", students);
    model.addAttribute("events", events);
    model.addAttribute("registrations", registrations);
    model.addAttribute("registration", new Registration());
    return "registrations";
  }

  @GetMapping("/error")
  public String showError() {
    return "error";
  }
}
