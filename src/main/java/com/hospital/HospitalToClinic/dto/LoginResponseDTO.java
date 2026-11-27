package com.hospital.HospitalToClinic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LoginResponseDTO {

    @NonNull
    private String token;
    private final String tokenType = "Bearer";
    @NonNull
    private String username;
    @NonNull
    private String role;



}
