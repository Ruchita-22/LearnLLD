package com.scaler.bookmyshow.service;

import com.scaler.bookmyshow.client.UserAuthenticationClient;
import com.scaler.bookmyshow.dto.authDto.LoginRequestDto;
import com.scaler.bookmyshow.dto.authDto.SignUpRequestDTO;
import com.scaler.bookmyshow.dto.authDto.UserDto;;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserAuthenticationService {
    @Autowired
    private UserAuthenticationClient userAuthenticationClient;
    public UserDto signUp(SignUpRequestDTO request) {
        return userAuthenticationClient.signUp(request);
    }

    public ResponseEntity<UserDto> login(LoginRequestDto request) {
        return userAuthenticationClient.login(request);
    }
    public ResponseEntity<UserDto> getUserDetails(Long userId) {
        return userAuthenticationClient.getUserDetails(userId);
    }
}
