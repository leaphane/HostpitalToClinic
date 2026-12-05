package com.hospital.HospitalToClinic.Alerts;

import com.hospital.HospitalToClinic.dto.FormInfoDTO;
import kong.unirest.HttpResponse;
import kong.unirest.Unirest;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendNotification(String topic, String message) {

        HttpResponse<String> response =
                Unirest.post("https://ntfy.sh/" + topic)
                        .header("Title", "Referral Notification")
                        .body(message)
                        .asString();

        System.out.println("NTFY STATUS: " + response.getStatus());
        System.out.println("NTFY RESPONSE: " + response.getBody());
        System.out.println("NTFY HEADERS: " + response.getHeaders());
    }
    public String hospitalDep(FormInfoDTO formDTO) {

        return """
            NEW PATIENT REFERRAL

            Clinic: %s

            Required Medication/Treatment: %s

            Referring Doctor:
            Name: %s
            HPCSA/SANC Number: %s
            Practice Number: %s
            """.formatted(
                formDTO.getReceivingFacility(),
                formDTO.getReqMedicineOrTreatment(),
                formDTO.getHealthcare_professional_name(),
                formDTO.getHPCSA_SANC_No(),
                formDTO.getPrNo()
        );
    }
    public String msgToClinic(FormInfoDTO formDTO) {

        return """
            NEW PATIENT REFERRAL

            Hospital: %s
            
            Received treatment: %s

            Required Medication/Treatment: %s

            Referring Doctor:
            Name: %s
            HPCSA/SANC Number: %s
            Practice Number: %s
            
            Date: %s
           
            """.formatted(
                formDTO.getHospital_name(),
                formDTO.getReqMedicineOrTreatment(),
                formDTO.getReceived_TreatmentOrMedication(),
                formDTO.getHealthcare_professional_name(),
                formDTO.getHPCSA_SANC_No(),
                formDTO.getPrNo(),
                formDTO.getDate()
        );
    }


}
