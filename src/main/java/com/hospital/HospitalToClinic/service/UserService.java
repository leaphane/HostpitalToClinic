package com.hospital.HospitalToClinic.service;

import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.ConflictException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder encoder;

    public Users registerUser(Users user) {

        if (userRepo.existsByUsername(user.getUsername())) {

            throw new ConflictException("User already exists");

        }

        return new Users(user.getUsername(), user.getName(), user.getUsername(), user.getEmail(),
                encoder.encode(user.getPasswordHash()), user.getRole() );
    }
}
