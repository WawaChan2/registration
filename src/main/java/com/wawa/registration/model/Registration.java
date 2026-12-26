package com.wawa.registration.model;

import java.time.Instant;

import com.wawa.registration.enums.RegistrationStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class Registration {
  private Long studentId;
  private Long eventId;
  private RegistrationStatus status;
  private Instant createdAt;
  private Instant updatedAt;
}
