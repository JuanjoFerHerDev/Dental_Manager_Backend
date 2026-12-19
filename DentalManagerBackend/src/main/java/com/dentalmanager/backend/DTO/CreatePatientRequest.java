package com.dentalmanager.backend.DTO;

import java.time.LocalDate;

public record CreatePatientRequest(
        String name,
        String lastName,
        String phoneNumber,
        String email,
        String dni,
        LocalDate birthDate
) {}