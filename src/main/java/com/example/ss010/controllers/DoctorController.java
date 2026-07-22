package com.example.ss010.controllers;

import com.example.ss010.models.dto.req.DoctorReq;
import com.example.ss010.models.dto.res.DoctorRes;
import com.example.ss010.models.dto.res.PageResponse;
import com.example.ss010.models.dto.wrapper.ApiResponse;
import com.example.ss010.models.services.IDoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final IDoctorService doctorService;
    @PostMapping
    public ResponseEntity<?> addNewDoctor(@Valid @ModelAttribute DoctorReq req) {
        return ResponseEntity.status(201).body(
                ApiResponse.builder()
                        .message("Add New Student Successfully")
                        .code(201)
                        .data(doctorService.createDoctor(req))
                        .build()
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateDoctor(@PathVariable Long id, @Valid @ModelAttribute  DoctorReq req){
        return ResponseEntity.status(200).body(
                ApiResponse.builder()
                        .message("Updated Book Successfully")
                        .code(200)
                        .data(doctorService.updateDoctor(id,req))
                        .build()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .message("Get Student Successfully")
                        .code(200)
                        .data(doctorService.findById(id))
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> dropout(@PathVariable Long id){
        doctorService.deleteDoctor(id);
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
                        .data(doctorService.findAll())
                        .build()
        );
    }

    @GetMapping("/pagination")
    public ResponseEntity<ApiResponse<PageResponse<DoctorRes>>> getDoctor(
            @PageableDefault(
                    page = 0,
                    size = 5,
                    sort = "id",
                    direction = Sort.Direction.ASC
            ) Pageable pageable, @RequestParam(value = "search", required = false) String search
    ){
        return ResponseEntity.ok(ApiResponse.<PageResponse<DoctorRes>>builder()
                .message("Fetched doctor successfully")
                .code(200)
                .data(doctorService.getPagedDoctor(pageable, search))
                .build());
    }
}
