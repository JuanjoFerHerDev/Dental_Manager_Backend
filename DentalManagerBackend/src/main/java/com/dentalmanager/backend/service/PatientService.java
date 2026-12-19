package com.dentalmanager.backend.service;

import com.dentalmanager.backend.DTO.CreatePatientRequest;
import com.dentalmanager.backend.model.Patient;
import com.dentalmanager.backend.repository.PatientRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.UUID;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }
    @Transactional
    public Patient createPatient(CreatePatientRequest request) {

        if (patientRepository.existsByDni(request.dni())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Un paciente con este DNI ya existe"
            );
        }

        Patient patient = new Patient();
        patient.setName(request.name());
        patient.setLastName(request.lastName());
        patient.setPhoneNumber(request.phoneNumber());
        patient.setEmail(request.email());
        patient.setDni(request.dni());
        patient.setBirthDate(request.birthDate());
        patient.setActive(true);

        return patientRepository.save(patient);
    }
    public List<Patient> getAllPatients() {
        List<Patient> patients = patientRepository.findByActiveTrue();
        if (patients.isEmpty()) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay pacientes registrados");
        }
        return patients;
    }

    public List<Patient> searchPatientsByName(String name) {

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre de búsqueda no puede estar vacío"
            );
        }

        List<Patient> patients = patientRepository.findByNameContainingIgnoreCaseAndActiveTrue(name.trim());

        if (patients.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se han encontrado pacientes con ese nombre"
            );
        }

        return patients;
    }
    public Patient deactivatePatient(UUID id) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se ha encontrado el paciente"));
        if (!patient.isActive()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El paciente ya está dado de baja"
            );
        }
        patient.setActive(false);
        return patientRepository.save(patient);
    }

}
