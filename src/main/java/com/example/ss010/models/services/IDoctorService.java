package com.example.ss010.models.services;

import com.example.ss010.models.dto.req.DoctorReq;
import com.example.ss010.models.dto.res.DoctorRes;
import com.example.ss010.models.dto.res.PageResponse;
import com.example.ss010.models.entities.Doctor;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IDoctorService {
    Doctor createDoctor(DoctorReq req);
    Doctor updateDoctor(Long id, DoctorReq req);
    Doctor findById(Long id);
    List<Doctor> findAll();
    void deleteDoctor(Long id);
    PageResponse<DoctorRes> getPagedDoctor(Pageable pageable, String search);
}
