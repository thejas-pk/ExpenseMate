package com.expensetracker.Expense.Tracker.controller;

import com.expensetracker.Expense.Tracker.entities.RefreshToken;
import com.expensetracker.Expense.Tracker.models.UserInfoDto;
import com.expensetracker.Expense.Tracker.responses.JwtResponseDto;
import com.expensetracker.Expense.Tracker.services.JWTService;
import com.expensetracker.Expense.Tracker.services.RefreshTokenService;
import com.expensetracker.Expense.Tracker.services.UserDetailsServiceImp;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class AuthController {

    @Autowired
    private JWTService jwtService;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private UserDetailsServiceImp userDetailsServiceImp;

    @PostMapping("auth/v1/signup")
    public ResponseEntity signUp(@RequestBody UserInfoDto userInfoDto){
        try{
           Boolean isSignedUp = userDetailsServiceImp.signupUser(userInfoDto);
           if(Boolean.FALSE.equals(isSignedUp)){
               return new ResponseEntity<>("Already Exist", HttpStatus.BAD_REQUEST); // 400 BAD REQUEST
           }
           RefreshToken refreshToken = refreshTokenService.createRefreshToken(userInfoDto.getUsername());
           String jwtToken = jwtService.generateToken(userInfoDto.getUsername());
           return new ResponseEntity<>(JwtResponseDto.builder()
                   .jwtToken(jwtToken)
                   .refreshToken(refreshToken.getToken())
                   .build(),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Exception in user service",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
