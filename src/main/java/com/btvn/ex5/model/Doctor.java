package com.btvn.ex5.model;

import com.btvn.ex5.validator.IValidIdDoctor;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Doctor {
    @NotBlank(message = "Mã bác sỹ không để trống!")
    @IValidIdDoctor
    private String id;

    @NotBlank(message = "Tên không để trống!")
    @Size(min = 5, max = 50, message = "Tên tu 5 - 50 kí tự! ")
    private String name;

    @NotBlank(message = "Chuyên khoa không để trống!")
    private String specialization;

    @NotNull(message = "Năm kinh nghiem không để trống!")
    @Min(value = 0)
    private int experience;

    @NotBlank(message = "SĐT không để trống!")
    @Pattern(regexp = "^0[13579][0-9]{8}$")
    private String phone;

    @NotBlank(message = "Địa chỉ không để trống!")
    private String address;

    @NotNull(message = "Ngày vào làm không để trống!")
    private LocalDate joinDate;

    private String avatar;



}
