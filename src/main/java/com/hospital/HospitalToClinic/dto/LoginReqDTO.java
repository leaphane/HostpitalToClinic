package com.hospital.HospitalToClinic.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LoginReqDTO {

    @NotBlank
    private String username;

    @NotBlank
    private String password;


}
