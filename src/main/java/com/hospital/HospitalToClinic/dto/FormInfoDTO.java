package com.hospital.HospitalToClinic.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDate;


@AllArgsConstructor
@Data
@NoArgsConstructor
public class FormInfoDTO {

    @NotBlank(message = "Patient name is required")
    @Size(max = 100)
    private String patient_name;

    @NotBlank(message = "Patient surname is required")
    @Size(max = 100)
    private String patient_surname;

    @NotNull(message = "Patient date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate patient_DOB;

    @NotBlank(message = "Patient contact number is required")
    @Pattern(
            regexp =  "^[0-9]{10}$",
            message = "Enter a valid contact number"
    )
    private String patient_contactNo;

    @NotBlank(message = "Healthcare professional name is required")
    private String healthcare_professional_name;

    @NotBlank(message = "Hospital name is required")
    private String hospital_name;

    @NotBlank(message = "Hospital contact number is required")
    @Pattern(
            regexp =  "^[0-9]{10}$",
            message = "Enter a valid hospital contact number"
    )
    private String hospital_contactNo;

    @NotBlank
    private String HPCSA_SANC_No;
    @NotBlank
    private String received_TreatmentOrMedication;
    @NonNull
    @FutureOrPresent
    private LocalDate date;
    @NotBlank
    private String prNo;
    @NotBlank
    private String receivingFacility;
    @NotBlank
    private String reqMedicineOrTreatment;


    public FormInfoDTO(
            String healthcare_professional_name,
            String HPCSA_SANC_No,
            String prNo

    ) {
        this.healthcare_professional_name = healthcare_professional_name;
        this.HPCSA_SANC_No = HPCSA_SANC_No;
        this.prNo = prNo;

    }
}

