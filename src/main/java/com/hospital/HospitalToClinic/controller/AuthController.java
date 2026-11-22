package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.ConflictException;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public Response<Users> registerUser(@RequestBody Users user) throws ConflictException {

        Users newUser = userService.registerUser(user);

        userRepo.save(newUser);
        return Response.success("User Registered successfully", newUser);
    }
}
