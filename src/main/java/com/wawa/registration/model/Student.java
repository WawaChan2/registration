package com.wawa.registration.model;

import java.time.Instant;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class Student {
  private Long id;
  private String matricNumber;
  private String name;
  private String email;
  private Instant createdAt;
  private Instant updatedAt;
}
