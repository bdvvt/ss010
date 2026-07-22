package com.example.ss010.models.services.impl;

import com.example.ss010.exceptions.NotFoundException;
import com.example.ss010.models.dto.req.DoctorReq;
import com.example.ss010.models.entities.Doctor;
import com.example.ss010.models.repositories.IDoctorRepository;
import com.example.ss010.models.services.IDoctorService;
import com.example.ss010.models.services.uploads.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements IDoctorService {
    private final IDoctorRepository doctorRepository;
    private final UploadService uploadService;

    @Override
    public Doctor createDoctor(DoctorReq req) {
        Doctor doctor = Doctor.builder()
                .fullName(req.getFullName())
                .specialty(req.getSpecialty())
                .phoneNumber(req.getPhoneNumber())
                .email(req.getEmail())
                .experienceYears(req.getExperienceYears())
                .avatarUrl(uploadService.upload(req.getAvatarFile()))
                .build();
        return doctorRepository.save(doctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        Doctor deleteDoctor = doctorRepository.findById(id).orElseThrow(() -> new NotFoundException("Doctor not found"));
        doctorRepository.delete(deleteDoctor);
    }

    @Override
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor findById(Long id) {
        return doctorRepository.findById(id).orElseThrow(() -> new NotFoundException("Doctor not found"));
    }

    @Override
    public Doctor updateDoctor(Long id, DoctorReq req) {
        Doctor updateDoctor = doctorRepository.findById(id).orElseThrow(() -> new NotFoundException("Doctor not found"));
        updateDoctor.setFullName(req.getFullName());
        updateDoctor.setSpecialty(req.getSpecialty());
        updateDoctor.setPhoneNumber(req.getPhoneNumber());
        updateDoctor.setEmail(req.getEmail());
        updateDoctor.setExperienceYears(req.getExperienceYears());
        updateDoctor.setAvatarUrl(uploadService.upload(req.getAvatarFile()));
        return doctorRepository.save(updateDoctor);
    }
}
