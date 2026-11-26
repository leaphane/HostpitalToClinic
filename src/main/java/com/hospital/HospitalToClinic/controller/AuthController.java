package com.hospital.HospitalToClinic.controller;

import com.hospital.HospitalToClinic.dto.FormInfoDTO;
import com.hospital.HospitalToClinic.dto.LoginReqDTO;
import com.hospital.HospitalToClinic.dto.LoginResponseDTO;
import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.ConflictException;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private UserService userService;


    @PostMapping("/login")
    public Response<LoginResponseDTO> loginUser(@RequestBody LoginReqDTO loginReq) {

        LoginResponseDTO loginResponse =  userService.getUser(loginReq);

        return Response.success("User logged in successfully", loginResponse);// i don't think that is it neccessry to return but check during testing
    }


    @PostMapping("/logout")
    public Response<Users> registerUser(@RequestBody Users user) throws ConflictException {

        Users newUser = userService.registerUser(user);

        return Response.success("User Registered successfully", newUser);
    }
//    @PostMapping("/form")
//    public Response<FormInfoDTO> reffInfo(@RequestBody FormInfoDTO formInfoDTO )//specific queue for each clinic appointment and the clinic the pharmarcy and the what what control within the hospital
//    {
//        // the service class is gonna try catch and that where netlify will comes in when it fails to send to the queues
//        // and have a way it gonna compensate just incase it fails to notify the systems
//        // and the format we are sending the info in is anther thing to think about
//
//
//    }
//    @GetMapping("/clinics")
//    public Response<?> listOfClinics(){
//        //returns a list of nearby clinics
//    }
    //and again since this is so secure, autofill straight from the db,(things like the doctors;s im what waht number)
// and add for an instance like this one where i had multiple appointment dates


//the other department's repoonsibility could be that they make sure that they nhave the medication instock to send to the hospital
// organise the endpoint(forms and clinic should be in one class)
    //make the admin endpoints to add/remove/change info people to the system
}
