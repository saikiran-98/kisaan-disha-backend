package com.example.kisaandisha.services;

import com.example.kisaandisha.dto.LoginRequest;
import com.example.kisaandisha.dto.LoginResponse;
import com.example.kisaandisha.dto.RegisterRequest;
import com.example.kisaandisha.enities.Users;
import com.example.kisaandisha.repositories.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo userRepository;

    public String register(RegisterRequest request) {

        if (userRepository.findByMobileNumber(
                request.getMobileNumber()).isPresent()) {

            return "Mobile number already registered";
        }

        Users user = Users.builder()
                .fullName(request.getFullName())
                .mobileNumber(request.getMobileNumber())
                .password(request.getPassword())
                .village(request.getVillage())
                .district(request.getDistrict())
                .state(request.getState())
                .preferredLanguage(request.getPreferredLanguage())
                .build();

        userRepository.save(user);

        return "User registered successfully";
    }


    public LoginResponse login(LoginRequest request) {


        Optional<Users> optionalUser =
                userRepository.findByMobileNumber(
                        request.getMobileNumber());

        if (optionalUser.isEmpty()) {

            throw new RuntimeException(
                    "User not found");
        }

        Users user = optionalUser.get();

        if (!user.getPassword()
                .equals(request.getPassword())) {

            throw new RuntimeException(
                    "Invalid password");
        }

        return new LoginResponse(

                user.getId(),

                user.getFullName(),

                user.getMobileNumber()
        );
    }
}