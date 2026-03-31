package com.example.jwt_test.DTO;

import jakarta.persistence.Column;

public record Sinup(
          String firstName,
          String lastName,
          String phoneNumber,
          String email,
          String password


) {
}
