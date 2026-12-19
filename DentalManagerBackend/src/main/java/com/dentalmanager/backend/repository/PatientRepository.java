package com.dentalmanager.backend.repository;

import com.dentalmanager.backend.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {

    boolean existsByDni(String dni);

    List<Patient> findByActiveTrue();

    List<Patient> findByNameContainingIgnoreCaseAndActiveTrue(String firstName);

}
