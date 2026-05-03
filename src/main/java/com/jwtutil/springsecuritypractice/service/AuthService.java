package com.jwtutil.springsecuritypractice.service;

import com.jwtutil.springsecuritypractice.payload.AuthenticationResult;
import com.jwtutil.springsecuritypractice.security.request.LoginRequest;
import com.jwtutil.springsecuritypractice.security.request.SignupRequest;
import com.jwtutil.springsecuritypractice.security.response.MessageResponse;
import com.jwtutil.springsecuritypractice.security.response.UserInfoResponse;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface AuthService {

    AuthenticationResult login(LoginRequest loginRequest);

    ResponseEntity<MessageResponse> register(SignupRequest signUpRequest);

    UserInfoResponse getCurrentUserDetails(Authentication authentication);

    ResponseCookie logoutUser();

//    UserResponse getAllSellers(Pageable pageable);
}
