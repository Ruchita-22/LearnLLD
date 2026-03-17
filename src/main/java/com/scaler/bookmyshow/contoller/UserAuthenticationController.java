package com.scaler.bookmyshow.contoller;

import com.scaler.bookmyshow.dto.authDto.LoginRequestDto;
import com.scaler.bookmyshow.dto.authDto.SignUpRequestDTO;
import com.scaler.bookmyshow.dto.authDto.UserDto;
import com.scaler.bookmyshow.service.UserAuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("user")
public class UserAuthenticationController {

    @Autowired
    private UserAuthenticationService userAuthenticationService;

    @PostMapping("signup")
    public ResponseEntity<UserDto> signUp(@RequestBody SignUpRequestDTO request){
        UserDto userDto = userAuthenticationService.signUp(request);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }
    @PostMapping("login")
    public ResponseEntity<UserDto> login(@RequestBody LoginRequestDto request){
        return userAuthenticationService.login(request);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserDetails(@PathVariable("id") Long userId) {
        return userAuthenticationService.getUserDetails(userId);
    }
}
