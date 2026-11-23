package com.hospital.HospitalToClinic.service;

import com.hospital.HospitalToClinic.dto.LoginReqDTO;
import com.hospital.HospitalToClinic.dto.LoginResponseDTO;
import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.ConflictException;
import com.hospital.HospitalToClinic.exeptions.NotFoundException;
import com.hospital.HospitalToClinic.response.Response;
import com.hospital.HospitalToClinic.security.JwtUtil;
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

    @Autowired
    private JwtUtil jwtUtil;

    public Users registerUser(Users user) {

        if (userRepo.existsByUsername(user.getUsername()).isPresent()) {

            throw new ConflictException("User already exists");

        }
        return userRepo.save(new Users(user.getUsername(), user.getName(), user.getUsername(), user.getEmail(),
                encoder.encode(user.getPasswordHash()), user.getRole()));// check how the body looks???

    }
    public LoginResponseDTO getUser(LoginReqDTO request) {

        String username = request.getUsername();
        Users user = userRepo.findByUsername(username)
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        // Check whether the supplied password matches the stored hash
        if (!encoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid username or password");
        }

        // Generate JWT
        String role = user.getRole();
        String token = jwtUtil.generateToken(username, role);

        return new LoginResponseDTO(token,username,role);

    }

}
