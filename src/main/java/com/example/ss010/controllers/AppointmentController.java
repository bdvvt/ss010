package com.example.ss010.controllers;

import com.example.ss010.models.dto.req.AppointmentReq;
import com.example.ss010.models.dto.req.DoctorReq;
import com.example.ss010.models.dto.wrapper.ApiResponse;
import com.example.ss010.models.services.IAppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final IAppointmentService appointmentService;
    @PostMapping
    public ResponseEntity<?> addNewAppointment(@Valid @ModelAttribute AppointmentReq req) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .message("Add New Appointment Successfully")
                        .code(201)
                        .data(appointmentService.createAppointment(req))
                        .build()
        );
    }
}
