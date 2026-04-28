package com.demo.test28.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Bắt buộc nhập mã SV")
    @Pattern(regexp = "^SV\\d{4}$", message = "Định dạng SV + 4 chữ số")
    @Column(unique = true)
    private String studentCode;

    @NotBlank(message = "Bắt buộc nhập họ tên")
    @Size(min = 5, max = 100, message = "Họ tên từ 5 - 100 ký tự")
    private String fullName;

    @NotBlank(message = "Bắt buộc nhập email")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotBlank(message = "Bắt buộc chọn ngành")
    private String major;

    @NotNull(message = "Bắt buộc nhập GPA")
    @Min(value = 0, message = "GPA từ 0.0")
    @Max(value = 10, message = "GPA đến 10.0")
    private Double gpa;
}