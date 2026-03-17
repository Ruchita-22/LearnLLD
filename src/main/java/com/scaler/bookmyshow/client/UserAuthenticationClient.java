package com.scaler.bookmyshow.client;

import com.scaler.bookmyshow.dto.authDto.LoginRequestDto;
import com.scaler.bookmyshow.dto.authDto.SignUpRequestDTO;
import com.scaler.bookmyshow.dto.authDto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class UserAuthenticationClient {
    @Autowired
    private RestTemplateBuilder restTemplateBuilder;

    @Value("${userauthenication.auth.api.url}")
    private String userAuthenicationAuthApi;
    @Value("${userauthenication.users.api.url}")
    private String userAuthenicationUsersApi;

    public UserDto signUp(SignUpRequestDTO request) {

        String url = userAuthenicationAuthApi+"/signup";
        RestTemplate restTemplate = restTemplateBuilder.build();
        UserDto userDto = restTemplate.postForObject(url, request, UserDto.class);
        return  userDto;
    }

    public ResponseEntity<UserDto> login(LoginRequestDto request) {
        String url = userAuthenicationAuthApi+"/login";
        RestTemplate restTemplate = restTemplateBuilder.build();
        UserDto userDto = restTemplate.postForObject(url, request, UserDto.class);
        return  new ResponseEntity<>(userDto, HttpStatus.OK);
    }
    public ResponseEntity<UserDto> getUserDetails(Long userId) {
        String url = userAuthenicationUsersApi+"/"+userId;
        System.out.println(url);
        RestTemplate restTemplate = restTemplateBuilder.build();
        UserDto userDto = restTemplate.getForObject(url,UserDto.class);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }

}
