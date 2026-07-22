package com.example.ss010.models.services;

import com.example.ss010.models.dto.req.AppointmentReq;
import com.example.ss010.models.entities.Appointment;

public interface IAppointmentService {
    Appointment createAppointment(AppointmentReq req);
}
