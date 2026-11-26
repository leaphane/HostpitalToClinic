package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.dto.FormInfoDTO;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.ClinicService;
import com.hospital.HospitalToClinic.service.FormReqService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/healthcare")
public class HealthcareController {

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private FormReqService formReqService;
    // Forms endpoints

    @PostMapping("/ form")
    private Response<Void> formInfo(@RequestBody FormInfoDTO formInfoDTO)
    {
        formReqService.sendFormInfo(formInfoDTO);
        return Response.success("Refferal sent", null);
    }
//    @GetMapping("/form"){ //consider quiry params
//
//    }

    // Clinics endpoints
    @GetMapping("/clinics")
    public Response<List<String>> getClinics() throws IOException {

        return Response.success("Clinic names", clinicService.getClinicNames());
    }
    // Hospitals endpoints
    @GetMapping("/hospitals")
    public Response<List<String>> getHospitals() throws IOException {

        return Response.success("Hospital names", clinicService.getHospitalNames());
    }

}//you gonna use the dlq to trigger a retry and have a timer for how long the msg sits there without being consumed then we gonna have a neflify notify now