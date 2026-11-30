package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.dto.FormInfoDTO;
import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.ClinicService;
import com.hospital.HospitalToClinic.service.FormService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/healthcare")
@CrossOrigin("http://127.0.0.1:5500")
public class HealthcareController {

    @Autowired
    private ClinicService clinicService;

    @Autowired
    private FormService formService;

    @Autowired
    private UserRepo userRepo;

    @PostMapping("/form")
    private Response<Void> formInfo(@Valid @RequestBody FormInfoDTO formInfoDTO)
    {
        formService.sendFormInfo(formInfoDTO);
        return Response.success("Referral sent", null);
    }
   @GetMapping("/form")
   private Response<FormInfoDTO> autoFillFields(Authentication authentication)
   {
     Users user = userRepo.findByUsername(authentication.getName()).get();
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

}