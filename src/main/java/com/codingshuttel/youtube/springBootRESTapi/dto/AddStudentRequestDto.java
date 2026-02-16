package com.codingshuttel.youtube.springBootRESTapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddStudentRequestDto {

    @NotBlank(message="Nmae is required")
    private String name;

    @Email
    @NotBlank(message="Email is required")
    private String email;
}
