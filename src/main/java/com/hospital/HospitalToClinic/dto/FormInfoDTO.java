package com.hospital.HospitalToClinic.dto;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@AllArgsConstructor
@Data
public class FormInfoDTO {

    private String patient_name;
    private String patient_surname;
    private  LocalDateTime patient_DOB;
    private  String patient_contactNo;
    private String doHealthcare_professional_name;//db// immidiatly after log in this fields should be filled
    private String hospital_name;//endpoint
    private String hospital_contactNo;//endpoint
    private String HPCSA_SANC_No;//db
    private String Received_TreatmentOrMedication;
    private LocalDateTime date;//dt now
    private String prNo;//db
    private String receivingFacility;//list
    private String reasonForRefferal;
    private String reqMedicineOrTreatment;// i can use find by for the auto fill in the service

}// make a contructor for the things that are gonna be strictly get and striclty post
