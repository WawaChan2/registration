package com.wawa.registration.model;

import java.time.Instant;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class Event {
  private Long id;
  private String title;
  private String description;
  private String venue;
  private LocalDateTime startDateTime;
  private LocalDateTime endDateTime;
  private Integer maxCapacity;
  private LocalDateTime registrationDeadline;
  private Instant createdAt;
  private Instant updatedAt;
}
