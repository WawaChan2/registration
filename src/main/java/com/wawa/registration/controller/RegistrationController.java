package com.wawa.registration.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wawa.registration.model.Registration;
import com.wawa.registration.service.RegistrationService;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {
  private final RegistrationService registrationService;

  public RegistrationController(RegistrationService registrationService) {
    this.registrationService = registrationService;
  }

  @PostMapping
  public int[] createRegistrations(@RequestBody List<Registration> registrations) {
    return registrationService.addRegistrations(registrations);
  }

  @GetMapping
  public List<Registration> getAllRegistrations() {
    return registrationService.getAllRegistrations();
  }

  @GetMapping
  public List<Registration> getRegistrationByStudentId(@RequestParam Long studentId) {
    return registrationService.getRegistrationsByStudentId(studentId);
  }

  @GetMapping
  public List<Registration> getRegistrationByEventId(@RequestParam Long eventId) {
    return registrationService.getRegistrationsByEventId(eventId);
  }
}
