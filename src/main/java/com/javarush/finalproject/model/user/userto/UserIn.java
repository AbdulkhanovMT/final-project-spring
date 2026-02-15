package com.javarush.finalproject.model.user;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserIn {

    @Min(0)
    @Max(64)
    @NotBlank(message = "The first name is required")
    private String firstName;

    @Min(0)
    @Max(64)
    @NotBlank(message = "The last name is required")
    private String lastName;

    @Min(8)
    @Max(128)
    @NotBlank(message = "The login is required")
    private String login;

    @Min(8)
    @Max(128)
    @Email(message = "The email is incorrect")
    @NotBlank(message = "The email is required")
    private String email;

    @Min(0)
    @Max(128)
    @NotBlank
    private String password;

    @NotBlank(message = "The role is required")
    @Pattern(regexp = "admin|guest|user|seller", flags = Pattern.Flag.CASE_INSENSITIVE)
    private String role;

    private byte[] image;

    private LocalDate birthday;

}
