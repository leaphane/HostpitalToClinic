package com.hospital.HospitalToClinic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class UpdateDTO {

    private String surname;
    private String email;
    private String password;
}