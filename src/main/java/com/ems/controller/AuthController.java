package com.ems.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.LoginRequestDTO;
import com.ems.dto.LoginResponseDTO;
import com.ems.entity.UserEntity;
import com.ems.repository.UserRepository;
import com.ems.security.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
//	private final JwtService jwtService;
//
//    public AuthController(JwtService jwtService) {
//        this.jwtService = jwtService;
//    }

//    @PostMapping("/login")
//    public LoginResponseDTO login(
//            @RequestBody LoginRequestDTO request) {
//
//        if ("prajwal".equals(request.getUsername())
//                && "12345".equals(request.getPassword())) {
//
//            String token =
//                    jwtService.generateToken(
//                            request.getUsername());
//
//            return new LoginResponseDTO(token);
//        }
//
//        throw new RuntimeException("Invalid Credentials");
//    }
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public AuthController(JwtService jwtService,
                          UserRepository userRepository, PasswordEncoder passwordEncoder) {

        this.jwtService = jwtService;
        this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
    }
    @PostMapping("/login")
    public LoginResponseDTO login(
            @RequestBody LoginRequestDTO request) {

        UserEntity user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
        
        System.out.println("DB Password = " + user.getPassword());
        System.out.println("Request Password = " + request.getPassword());
        System.out.println("Username from Request = "
                + request.getUsername());

        System.out.println("Password from Request = "
                + request.getPassword());

        System.out.println("Username from DB = "
                + user.getUsername());

        System.out.println("Password from DB = "
                + user.getPassword());

//        if (!user.getPassword()
//                .equals(request.getPassword())) {
//
//            throw new RuntimeException(
//                    "Invalid Credentials");
//        }
        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException(
                    "Invalid Credentials");
        }
        
        String token =
                jwtService.generateToken(
                        user.getUsername());

        return new LoginResponseDTO(token);
    }


}

