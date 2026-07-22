package com.example.ss010.models.services;

import com.example.ss010.models.dto.req.DoctorReq;
import com.example.ss010.models.entities.Doctor;

import java.util.List;

public interface IDoctorService {
    Doctor createDoctor(DoctorReq req);
    Doctor updateDoctor(Long id, DoctorReq req);
    Doctor findById(Long id);
    List<Doctor> findAll();
    void deleteDoctor(Long id);
}
