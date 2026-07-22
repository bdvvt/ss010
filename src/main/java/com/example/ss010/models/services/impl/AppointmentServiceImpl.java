package com.example.ss010.models.services.impl;

import com.example.ss010.exceptions.NotFoundException;
import com.example.ss010.models.dto.req.AppointmentReq;
import com.example.ss010.models.dto.res.DoctorRes;
import com.example.ss010.models.entities.Appointment;
import com.example.ss010.models.entities.Doctor;
import com.example.ss010.models.entities.Patient;
import com.example.ss010.models.repositories.IAppointmentRepository;
import com.example.ss010.models.repositories.IDoctorRepository;
import com.example.ss010.models.repositories.IPatientRepository;
import com.example.ss010.models.services.IAppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements IAppointmentService {
    private final IAppointmentRepository appointmentRepository;
    private final IPatientRepository patientRepository;
    private final IDoctorRepository doctorRepository;

    @Override
    public Appointment createAppointment(AppointmentReq req) {
        Doctor doctor = doctorRepository.findById(req.getDoctorId()).orElseThrow(() -> new NotFoundException("Not found id " + req.getDoctorId()));
        Patient patient = patientRepository.findById(req.getPatientId()).orElseThrow(() -> new NotFoundException("Not found id " + req.getPatientId()));
        Appointment appointment = Appointment.builder()
                .appointmentDate(req.getAppointmentDate())
                .reason(req.getReason())
                .status("PENDING")
                .patient(patient)
                .doctor(doctor)
                .build();
        return appointmentRepository.save(appointment);
    }
}
