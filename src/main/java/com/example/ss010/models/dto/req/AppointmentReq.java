package com.example.ss010.models.dto.req;

import com.example.ss010.models.dto.res.DoctorRes;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AppointmentReq {
    @NotNull(message = "Thời gian khám không được để trống")
    @Future(message = "Thời gian đặt lịch khám phải ở trong tương lai")
    private LocalDateTime appointmentDate;

    @NotBlank(message = "Lý do khám không được để trống")
    private String reason;

    @NotNull(message = "ID bệnh nhân không được để trống")
    private Long patientId;

    @NotNull(message = "ID bác sĩ không được để trống")
    private Long doctorId;
}
