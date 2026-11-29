package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.UserConflictException;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@PreAuthorize("hasRole('ADMIN')")
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    //register
    @PostMapping("/register")
    public Response<Users> registerUser(@Valid @RequestBody Users user) throws UserConflictException {

        Users newUser = adminService.registerUser(user);

        return Response.success("User Registered successfully", newUser);
    }
    //delete
    @DeleteMapping("/delete")
    public ResponseEntity<Response<Void>> deleteUser(@RequestBody String username){
         adminService.deleteUser(username);
         return ResponseEntity.noContent().build();
    }
    //update
}
