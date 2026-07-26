package com.example.ss010.controllers;

import com.example.ss010.models.dto.req.PatientReq;
import com.example.ss010.models.dto.wrapper.ApiResponse;
import com.example.ss010.models.services.IPatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
@Slf4j
public class PatientController {
    private final IPatientService patientService;
    @PostMapping
    public ResponseEntity<?> addNewPatient(@Valid @ModelAttribute PatientReq req) {
        log.info("Received request to add patient: {}", req.getFullName());
        if (req.getDateOfBirth() != null) {
            int age = Period.between(req.getDateOfBirth(), LocalDate.now()).getYears();
            if (age > 120) {
                log.warn("Patient {} has unusually high age: {} years old", req.getFullName(), age);
            }
        }
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .message("Add New Patient Successfully")
                        .code(201)
                        .data(patientService.createPatient(req))
                        .build()
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePatient(@PathVariable Long id, @Valid @ModelAttribute  PatientReq req){
        log.info("Received request to update patient with ID: {}", id);
        return ResponseEntity.status(200).body(
                ApiResponse.builder()
                        .message("Updated Patient Successfully")
                        .code(200)
                        .data(patientService.updatePatient(id,req))
                        .build()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        log.info("Fetching patient details for ID: {}", id);
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .message("Get Patient Successfully")
                        .code(200)
                        .data(patientService.findById(id))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> dropout(@PathVariable Long id){
        patientService.deletePatient(id);
        log.info("Deleting patient with ID: {}", id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                ApiResponse.builder()
                        .message("Delete Patient Successfully")
                        .code(204)
                        .data(null)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        log.info("Fetching list of all patients");
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .message("Get Patient Successfully")
                        .code(200)
                        .data(patientService.findAll())
                        .build()
        );
    }

}
