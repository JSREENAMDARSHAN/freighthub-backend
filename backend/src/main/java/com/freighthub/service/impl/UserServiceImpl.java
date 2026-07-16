package com.freighthub.service.impl;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.freighthub.dto.UserRegistrationRequest;
import com.freighthub.entity.User;
import com.freighthub.exception.UserAlreadyExistsException;
import com.freighthub.repository.UserRepository;
import com.freighthub.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String registerUser(UserRegistrationRequest request) {

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(
        passwordEncoder.encode(request.getPassword())
);
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());
        if(userRepository.existsByEmail(request.getEmail())){

        throw new UserAlreadyExistsException(
                "Email already registered");

        }
        userRepository.save(user);

        return "User Registered Successfully";
    }
}