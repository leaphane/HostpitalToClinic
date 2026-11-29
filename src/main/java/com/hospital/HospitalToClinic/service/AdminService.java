package com.hospital.HospitalToClinic.service;

import com.hospital.HospitalToClinic.dto.UpdateDTO;
import com.hospital.HospitalToClinic.entity.UserRepo;
import com.hospital.HospitalToClinic.entity.Users;
import com.hospital.HospitalToClinic.exeptions.UserConflictException;
import com.hospital.HospitalToClinic.exeptions.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.beans.Encoder;

@Service
public class AdminService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder encoder;

    public Users registerUser(Users user) {

        if (userRepo.existsByUsername(user.getUsername())) {

            throw new UserConflictException("User already exists");

        }
        return userRepo.save(new Users(user.getUsername(), user.getName(), user.getUsername(), user.getEmail(),
                encoder.encode(user.getPasswordHash()), user.getRole(), user.getPrNo(), user.getHPCSA_NUM()));// check how the body looks???

    }

    public void deleteUser(String username) {

        if (userRepo.findByUsername(username).isEmpty()) {
            throw new UserNotFoundException("Username does not exist");
        }

        userRepo.deleteByUsername(username);
    }
    public void updateUser(String username, UpdateDTO request) {

        Users existingUser = userRepo.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("Username does not exist"));

        if (request.getSurname() != null) {
            existingUser.setSurname(request.getSurname());
        }

        if (request.getEmail() != null) {
            existingUser.setEmail(request.getEmail());
        }

        if (request.getPassword() != null) {
            existingUser.setPasswordHash(
                    encoder.encode(request.getPassword())
            );
        }

        userRepo.save(existingUser);
    }
}
