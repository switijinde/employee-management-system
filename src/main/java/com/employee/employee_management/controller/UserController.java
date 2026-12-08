package com.employee.employee_management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.employee.employee_management.dto.AuthResponse;
import com.employee.employee_management.dto.UserLoginDTO;
import com.employee.employee_management.dto.UserRegistrationDTO;
import com.employee.employee_management.entity.User;
import com.employee.employee_management.service.JwtService;
import com.employee.employee_management.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;
    private final JwtService jwtService;

    public UserController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(
            @Valid @RequestBody UserRegistrationDTO dto) {

        User user = userService.registerUser(dto);

        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(
            @Valid @RequestBody UserLoginDTO dto) {

        User user = userService.loginUser(dto);

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );

        AuthResponse response = new AuthResponse(
                token,
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );

        return ResponseEntity.ok(response);
    }
}