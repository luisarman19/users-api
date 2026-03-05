package com.luis.usersapi.model;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class User {

    private UUID id;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String name;

@Pattern(
    regexp = "^\\+?[0-9 ]{10,20}$",
    message = "Phone must be valid"
)
private String phone;

    @NotBlank
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Pattern(regexp = "^[A-Z]{4}[0-9]{6}[A-Z0-9]{3}$", message = "tax_id must be valid RFC format")
    private String taxId;

    private LocalDateTime createdAt;

    private List<Address> addresses;
}