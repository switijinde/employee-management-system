
package com.employee.employee_management.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.employee.employee_management.dto.UserLoginDTO;
import com.employee.employee_management.dto.UserRegistrationDTO;
import com.employee.employee_management.entity.User;
import com.employee.employee_management.exception.DuplicateEmailException;
import com.employee.employee_management.repository.UserRepository;
import com.employee.employee_management.exception.InvalidCredentialsException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(UserRegistrationDTO dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEmailException(
                    "Email already registered!");
        }

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        // Encrypt password using BCrypt
        user.setPassword(
                passwordEncoder.encode(dto.getPassword()));

        // Default role for new registration
        user.setRole("USER");

        return userRepository.save(user);
    }
    
    public User loginUser(UserLoginDTO dto) {

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException(
                        "Invalid email or password!"
                ));

        if (!passwordEncoder.matches(
                dto.getPassword(),
                user.getPassword())) {

            throw new InvalidCredentialsException(
                    "Invalid email or password!"
            );
        }

        return user;
    }
}
