package com.wawa.registration.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.wawa.registration.model.Registration;
import com.wawa.registration.service.RegistrationService;

@Controller
@RequestMapping("/registrations")
public class RegistrationController {
  private final RegistrationService registrationService;

  public RegistrationController(RegistrationService registrationService) {
    this.registrationService = registrationService;
  }

  @PostMapping
  public String createRegistration(@ModelAttribute("registration") Registration registration,
      RedirectAttributes redirectAttributes) {
    try {
      registrationService.addRegistrations(List.of(registration));
    } catch (IllegalArgumentException e) {
      redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
      return "redirect:/registrations/error";
    }

    return "redirect:/registrations";
  }

  @GetMapping
  public String getAllRegistrations(Model model) {
    List<Registration> registrations = registrationService.getAllRegistrations();
    model.addAttribute("registrations", registrations);
    return "registrations";
  }

  @GetMapping(params = "studentId")
  public String getRegistrationByStudentId(@RequestParam Long studentId, Model model) {
    List<Registration> registrations = registrationService.getRegistrationsByStudentId(studentId);
    model.addAttribute("registrations", registrations);
    return "registrations";
  }

  @GetMapping(params = "eventId")
  public String getRegistrationByEventId(@RequestParam Long eventId, Model model) {
    List<Registration> registrations = registrationService.getRegistrationsByEventId(eventId);
    model.addAttribute("registrations", registrations);
    return "registrations";
  }

  @GetMapping("/error")
  public String showError() {
    return "error";
  }
}
