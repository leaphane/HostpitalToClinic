package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.dto.FormInfoDTO;
import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.ClinicService;
import com.hospital.HospitalToClinic.service.FormService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/healthcare")
@PreAuthorize("hasRole('DOCTOR')")
public class HealthcareController {

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private FormService formService;

    @Autowired
    private UserRepo userRepo;

    @PostMapping("/form")
    private Response<Void> formInfo(@RequestBody @Valid FormInfoDTO formInfoDTO)
    {
        formService.sendFormInfo(formInfoDTO);
        return Response.success("Refferal sent", null);
    }
   @GetMapping("/form")
   private Response<FormInfoDTO> autoFillFields(Neo4jProperties.Authentication authentication)
   {
     Users user = userRepo.findByUsername(authentication.getUsername()).get();
     FormInfoDTO autoFillInfo = formService.getFormInfo(user);
     return Response.success("Autofill fields", autoFillInfo);
   }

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

}//you gonna use the dlq to trigger a retry and have a timer for how long the msg sits there without being consumed then we gonna have a notify msg