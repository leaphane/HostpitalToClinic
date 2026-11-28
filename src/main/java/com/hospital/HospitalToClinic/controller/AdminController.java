package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.UserConflictException;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    //register
    @PostMapping("/register")
    public Response<Users> registerUser(@RequestBody Users user) throws UserConflictException {

        Users newUser = adminService.registerUser(user);

        return Response.success("User Registered successfully", newUser);
    }
    //delete

    //update
}
