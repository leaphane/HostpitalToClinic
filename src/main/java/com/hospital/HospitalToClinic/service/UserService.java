package com.hospital.HospitalToClinic.service;

import com.hospital.HospitalToClinic.dto.LoginReqDTO;
import com.hospital.HospitalToClinic.dto.LoginResponseDTO;
import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.ConflictException;
import com.hospital.HospitalToClinic.exeptions.NotFoundException;
import com.hospital.HospitalToClinic.response.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder encoder;

    public Users registerUser(Users user) {

        if (userRepo.existsByUsername(user.getUsername()).isPresent()) {

            throw new ConflictException("User already exists");

        }
        return userRepo.save(new Users(user.getUsername(), user.getName(), user.getUsername(), user.getEmail(),
                encoder.encode(user.getPasswordHash()), user.getRole()));// check how the body looks???

    }
    public LoginResponseDTO getUser(LoginReqDTO request) {

        Users user = userRepo.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        // Check whether the supplied password matches the stored hash
        if (!encoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid username or password");
        }

        // Generate JWT


    }

}
