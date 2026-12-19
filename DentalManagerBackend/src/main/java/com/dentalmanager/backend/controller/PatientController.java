package com.dentalmanager.backend.controller;

import com.dentalmanager.backend.DTO.CreatePatientRequest;
import com.dentalmanager.backend.model.Patient;
import com.dentalmanager.backend.service.PatientService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<Patient> createPatient(
            @RequestBody CreatePatientRequest request) {
        Patient createdPatient = patientService.createPatient(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPatient);
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        List<Patient> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
    }
    @GetMapping("/search/{name}")
    public ResponseEntity<List<Patient>> searchPatients(@PathVariable String name) {

        List<Patient> patients = patientService.searchPatientsByName(name);
        return ResponseEntity.ok(patients);
    }
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Patient> deactivatePatient(@PathVariable UUID id) {

        Patient patient = patientService.deactivatePatient(id);
        return ResponseEntity.ok(patient);
    }
}
