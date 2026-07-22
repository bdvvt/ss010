package com.example.ss010.models.repositories;

import com.example.ss010.models.entities.Appointment;
import com.example.ss010.models.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAppointmentRepository extends JpaRepository<Appointment,Long> {
}
