package com.hospital.HospitalToClinic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
public class FormInfoDTO {

    private String patient_name;
    private String patient_surname;
    private String doctor;
    private String hospital_name;
    private LocalDateTime dateTime;//this one also
    private String prNo;
    private String message; //find a diffent name for this
    private String clinic; // endpoint with list of clinics avalilable to it (and think about how
    //thsi is gonna be like as in how the data is gonna be fed to the system
    private String reasonForRefferal;
    private String

}
