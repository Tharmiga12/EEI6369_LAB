package com.ousl.lab.lab.dto;

public record StudentDTO(
    String registrationNumber,
    String fullName,
    String email,
    String programme
) {
}