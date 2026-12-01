package com.maksles.medicalclinic.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

// parametry wyszukiwania z URL - każde pole jest opcjonalne
public record SearchPatientCommand(
        String email,
        String idCardNo,
        String firstName,
        String lastName,
        String phoneNumber,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthday
) {
}
