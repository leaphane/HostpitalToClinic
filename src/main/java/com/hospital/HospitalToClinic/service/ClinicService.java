package com.hospital.HospitalToClinic.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class ClinicService {

    public List<String> getClinicNames() throws IOException {

        return new ClassPathResource("data/pta_west_public_clinics.csv")
                .getContentAsString(StandardCharsets.UTF_8)
                .lines()
                .skip(1)
                .map(line -> line.split(",")[0])
                .toList();

    }

    public List<String> getHospitalNames() throws IOException {
        return new ClassPathResource("data/pta_west_public_hospitals.csv")
                .getContentAsString(StandardCharsets.UTF_8)
                .lines()
                .skip(1)
                .map(line -> line.split(",")[0])
                .toList();
    }
}
