package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.ClinicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/healthcare")
public class HealthcareController {

    @Autowired
    private ClinicService clinicService;
    // Forms endpoints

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