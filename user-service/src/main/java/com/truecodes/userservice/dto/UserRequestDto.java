package com.truecodes.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequestDto {
    @NotBlank
    private String username;

    @NotBlank
    @Email
    private String email;

    private String firstName;

    private String lastName;

    private String address;

    @Size(max=10, min = 10)
    private String dob;

    private String phoneNumber;

}
