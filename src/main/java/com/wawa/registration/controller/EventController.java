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

import com.wawa.registration.model.Event;
import com.wawa.registration.service.EventService;

@Controller
@RequestMapping("/events")
public class EventController {
  private final EventService eventService;

  public EventController(EventService eventService) {
    this.eventService = eventService;
  }

  @PostMapping
  public String createEvent(@ModelAttribute("event") Event event, RedirectAttributes redirectAttributes) {
    try {
      eventService.registerEvent(event);
    } catch (Exception e) {
      redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
      return "redirect:/events/error";
    }

    return "redirect:/events";
  }

  @GetMapping
  public String getAllEvents(Model model) {
    List<Event> events = eventService.getAllEvents();
    model.addAttribute("events", events);
    model.addAttribute("event", new Event());
    return "events";
  }

  @GetMapping("/{id}")
  public String getEventById(@PathVariable Long id, Model model) {
    Optional<Event> event = eventService.getEventById(id);
    model.addAttribute("event", event.orElse(null));
    return "event-detail";
  }

  @GetMapping("/error")
  public String showError() {
    return "error";
  }
}
