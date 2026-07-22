package com.example.ss010.controllers;

import com.example.ss010.models.dto.req.DoctorReq;
import com.example.ss010.models.dto.req.PatientReq;
import com.example.ss010.models.dto.wrapper.ApiResponse;
import com.example.ss010.models.services.IPatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {
    private final IPatientService patientService;
    @PostMapping
    public ResponseEntity<?> addNewPatient(@Valid @ModelAttribute PatientReq req) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .message("Add New Student Successfully")
                        .code(201)
                        .data(patientService.createPatient(req))
                        .build()
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePatient(@PathVariable Long id, @Valid @ModelAttribute  PatientReq req){
        return ResponseEntity.status(200).body(
                ApiResponse.builder()
                        .message("Updated Book Successfully")
                        .code(200)
                        .data(patientService.updatePatient(id,req))
                        .build()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .message("Get Student Successfully")
                        .code(200)
                        .data(patientService.findById(id))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> dropout(@PathVariable Long id){
        patientService.deletePatient(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                ApiResponse.builder()
                        .message("Updated Book Successfully")
                        .code(204)
                        .data(null)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .message("Get Students Successfully")
                        .code(200)
                        .data(patientService.findAll())
                        .build()
        );
    }
}
