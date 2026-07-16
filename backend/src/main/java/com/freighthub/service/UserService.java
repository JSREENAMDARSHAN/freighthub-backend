package com.freighthub.service;

import com.freighthub.dto.UserRegistrationRequest;

public interface UserService {

    String registerUser(UserRegistrationRequest request);

}   