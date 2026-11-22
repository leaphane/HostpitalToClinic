package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.ConflictException;
import com.hospital.HospitalToClinic.response.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


public class AuthController {


    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder encoder;


    @PostMapping("/signup")
    public Response<Users> registerUser(@RequestBody Users user) throws ConflictException {

        if (userRepo.existsByUsername(user.getUsername())) {

          throw new ConflictException("User already exists");

        }

        Users newUser = new Users(user.getUsername(), user.getName(), user.getUsername(), user.getEmail(),
                encoder.encode(user.getPasswordHash()), user.getRole() );

        userRepo.save(newUser);
        return Response.success("User Registered successfully", newUser);
    }
}
