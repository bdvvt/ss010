package com.example.ss010.models.dto.req;


import com.example.ss010.validations.annotations.FileExtension;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorReq {
    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    @NotBlank(message = "Chuyên khoa không được để trống")
    private String specialty;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^(03|05|07|08|09[2689])[0-9]{7}$",message = "Số điện thoại không đúng định dạng việt nam")
    private String phoneNumber;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotNull(message = "Số năm kinh nghiệm không được để trống")
    @Min(value = 0, message = "Số năm kinh nghiệm phải lớn hơn hoặc bằng 0")
    private Integer experienceYears;

    @FileExtension(allowedExtensions = {".jpg",".png",".webp"},message = "File không đúng định dạng")
    private MultipartFile avatarFile;
}
