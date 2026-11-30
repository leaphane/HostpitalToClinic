package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.dto.UpdateDTO;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.UserConflictException;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.AdminService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@PreAuthorize("hasRole('ADMIN')")
@RequestMapping("/api/admin")
@CrossOrigin("http://127.0.0.1:5500")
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
    @Transactional
    @DeleteMapping("/delete/{username}")
    public ResponseEntity<Response<Void>> deleteUser(@PathVariable String username){
         adminService.deleteUser(username);
         return ResponseEntity.noContent().build();
    }
    //update
    @PatchMapping("/update/{username}")
    public ResponseEntity<String> updateUser(
            @PathVariable String username,
        @RequestBody UpdateDTO request) {

        adminService.updateUser(username, request);

        return ResponseEntity.ok("User updated successfully");
    }
}
