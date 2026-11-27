package com.hospital.HospitalToClinic.service;

import com.hospital.HospitalToClinic.dto.LoginReqDTO;
import com.hospital.HospitalToClinic.dto.LoginResponseDTO;
import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.security.JwtUtil;
import com.hospital.HospitalToClinic.security.TokenBlacklistService;
import jakarta.servlet.http.HttpServletRequest;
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

    @Autowired
    private TokenBlacklistService blacklistService;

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

    public boolean logoutUser(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return false;
        }

        String token = authHeader.substring(7);
        blacklistService.blacklist(token);
        return true;

    }
}
