package com.wawa.registration.model;

import com.wawa.registration.enums.RegistrationStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class DisplayRegistration {
  private String studentName;
  private String eventTitle;
  private RegistrationStatus status;
}
