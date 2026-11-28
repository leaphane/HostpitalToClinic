package com.hospital.HospitalToClinic.controller;
import com.hospital.HospitalToClinic.dto.LoginReqDTO;
import com.hospital.HospitalToClinic.dto.LoginResponseDTO;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Response<LoginResponseDTO> loginUser(@RequestBody @Valid LoginReqDTO loginReq) {

        LoginResponseDTO loginResponse =  userService.getUser(loginReq);

        return Response.success("User logged in successfully", loginResponse);// i don't think that is it neccessry to return but check during testing
    }

    @PostMapping("/logout")
    public ResponseEntity< Response <Void> >logoutUser(HttpServletRequest request) {

      boolean isBearertokenPresent = userService.logoutUser(request);

      if(!isBearertokenPresent){
          return ResponseEntity.badRequest().body(Response.error(400, "Missing bearer token"));
      }
      return ResponseEntity.ok(Response.success("Logged out successfully", null));

    }
    //if there is no straightforward simple way to get the user's  role, then use authentication to get the user and then quiry their role
//


// and add for an instance like this one where i had multiple appointment dates


//the other department's repoonsibility could be that they make sure that they nhave the medication instock to send to the hospital

}
