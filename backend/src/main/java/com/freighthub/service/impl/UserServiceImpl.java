package com.freighthub.service.impl;

import org.springframework.stereotype.Service;

import com.freighthub.dto.UserRegistrationRequest;
import com.freighthub.entity.User;
import com.freighthub.repository.UserRepository;
import com.freighthub.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String registerUser(UserRegistrationRequest request) {

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());

        userRepository.save(user);

        return "User Registered Successfully";
    }
}