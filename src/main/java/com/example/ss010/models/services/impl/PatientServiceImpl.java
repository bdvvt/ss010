package com.example.ss010.models.services.impl;

import com.example.ss010.exceptions.NotFoundException;
import com.example.ss010.models.dto.req.PatientReq;
import com.example.ss010.models.entities.Doctor;
import com.example.ss010.models.entities.Patient;
import com.example.ss010.models.repositories.IPatientRepository;
import com.example.ss010.models.services.IPatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements IPatientService {
    private final IPatientRepository patientRepository;
    @Override
    public Patient createPatient(PatientReq req) {
        log.info("Saving new patient entity to database for email: {}", req.getEmail());
        Patient patient = Patient.builder()
                .fullName(req.getFullName())
                .email(req.getEmail())
                .phoneNumber(req.getPhoneNumber())
                .dateOfBirth(req.getDateOfBirth())
                .address(req.getAddress())
                .build();
        return patientRepository.save(patient);
    }

    @Override
    public void deletePatient(Long id) {
        log.info("Deleting patient record with ID: {}", id);
        Patient deletePatient = patientRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found id " + id));
        patientRepository.delete(deletePatient);
    }

    @Override
    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    @Override
    public Patient findById(Long id) {
        return patientRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found id " + id));
    }

    @Override
    public Patient updatePatient(Long id, PatientReq req) {
        log.info("Updating patient record for ID: {}", id);
        Patient updatePatient = patientRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found id " + id));
        updatePatient.setFullName(req.getFullName());
        updatePatient.setEmail(req.getEmail());
        updatePatient.setPhoneNumber(req.getPhoneNumber());
        updatePatient.setDateOfBirth(req.getDateOfBirth());
        updatePatient.setAddress(req.getAddress());
        return patientRepository.save(updatePatient);
    }
}
