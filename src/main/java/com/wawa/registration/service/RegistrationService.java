package com.wawa.registration.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wawa.registration.enums.RegistrationStatus;
import com.wawa.registration.model.DisplayRegistration;
import com.wawa.registration.model.Registration;
import com.wawa.registration.repository.RegistrationRepository;

@Service
public class RegistrationService {
  private final RegistrationRepository registrationRepository;

  public RegistrationService(RegistrationRepository registrationRepository) {
    this.registrationRepository = registrationRepository;
  }

  @Transactional
  public int[] addRegistrations(List<Registration> registrations) {
    registrations.forEach(registration -> {
      if (registration.getStatus() != RegistrationStatus.PENDING)
        throw new IllegalArgumentException("Pending should be the default status");
    });

    return registrationRepository.save(registrations);
  }

  public List<DisplayRegistration> getAllRegistrations() {
    return registrationRepository.findAll();
  }

  public List<DisplayRegistration> getRegistrationsByStudentId(Long studentId) {
    return registrationRepository.findByStudentId(studentId);
  }

  public List<DisplayRegistration> getRegistrationsByEventId(Long eventId) {
    return registrationRepository.findByEventId(eventId);
  }
}
