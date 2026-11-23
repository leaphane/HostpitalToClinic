package com.hospital.HospitalToClinic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LoginResponseDTO {

    private String token;
    //private String tokenType = "Bearer";
    private String username;
    private String role;



}
