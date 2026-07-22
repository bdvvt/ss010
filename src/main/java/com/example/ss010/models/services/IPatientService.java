package com.example.ss010.models.services;

import com.example.ss010.models.dto.req.DoctorReq;
import com.example.ss010.models.dto.req.PatientReq;
import com.example.ss010.models.entities.Doctor;
import com.example.ss010.models.entities.Patient;

import java.util.List;

public interface IPatientService {
    Patient createPatient(PatientReq req);
    Patient updatePatient(Long id, PatientReq req);
    Patient findById(Long id);
    List<Patient> findAll();
    void deletePatient(Long id);
}
