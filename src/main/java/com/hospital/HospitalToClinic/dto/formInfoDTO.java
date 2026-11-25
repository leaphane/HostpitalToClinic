package com.hospital.HospitalToClinic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
public class formInfoDTO {

    private String patient_name;
    private String patient_surname;
    private String doctor;
    private String hospital_name;
    private LocalDateTime dateTime;//this one also
    private String prNo;
    private String message; //find a diffent name for this

}
