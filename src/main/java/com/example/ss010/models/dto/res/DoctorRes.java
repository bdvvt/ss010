package com.example.ss010.models.dto.res;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorRes {
    private Long id;
    private String fullName;
    private String specialty;
    private String phoneNumber;
    private String email;
    private Integer experienceYears;
    private String avatarFile;
}
