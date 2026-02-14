package com.medistore.medistore.service;

import com.medistore.medistore.dto.LoginRequest;

public interface AuthService {
    String login(LoginRequest request);
}

