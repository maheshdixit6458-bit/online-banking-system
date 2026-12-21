package com.maxbank.onlinebankingsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
//record is a special kind of class in Java that is used to model immutable data.
// It automatically generates boilerplate code such as
// constructors, getters, equals(), hashCode(), and toString() methods
// based on the fields defined in the record.
// Records are particularly useful for representing simple data structures or value objects.
public record CustomerRegistrationRequest(
        @NotBlank(message = "Full Name is required")
        @Size(max = 100,message = "Full Name must not exceed 100 characters")
        String fullName,
        @NotBlank(message = "Email is required")
        @Email(message = "Enter a Valid Email Address")
        @Size(max = 150, message = "Email must not exceed 150 characters")
        String email,
        @Pattern(regexp = "^[0-9]{10,15}$",
        message = "Phone number must be between 10 and 15 digits")
        String phone
) {
}
