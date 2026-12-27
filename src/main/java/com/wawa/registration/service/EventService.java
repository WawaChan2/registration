package com.wawa.registration.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wawa.registration.model.Event;
import com.wawa.registration.repository.EventRepository;

@Service
public class EventService {
  private final EventRepository eventRepository;

  public EventService(EventRepository eventRepository) {
    this.eventRepository = eventRepository;
  }

  @Transactional
  public int registerEvent(Event event) {
    LocalDateTime startDateTime = event.getStartDatetime();
    LocalDateTime endDateTime = event.getEndDatetime();
    LocalDateTime registrationDeadline = event.getRegistrationDeadline();

    if (startDateTime.compareTo(endDateTime) > 0)
      throw new IllegalArgumentException("Start datetime must be before end datetime");

    if (registrationDeadline.compareTo(startDateTime) > 0)
      throw new IllegalArgumentException("Registration deadline must be before start datetime");

    return eventRepository.save(event);
  }

  public List<Event> getAllEvents() {
    return eventRepository.findAll();
  }

  public Optional<Event> getEventById(Long id) {
    return eventRepository.findById(id);
  }
}
