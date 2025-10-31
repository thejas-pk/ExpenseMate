package com.expensetracker.Expense.Tracker.utils;

import com.expensetracker.Expense.Tracker.models.UserInfoDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.StringUtils;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ValidationUtil {

    public static void validateUserAttributes(UserInfoDto userInfoDto) {

        if(userInfoDto == null){
            throw new IllegalArgumentException("User Details cannot be null");
        }

        if(!StringUtils.hasText(userInfoDto.getUsername())){
            throw new IllegalArgumentException("Username cannot be empty");
        }

        if(userInfoDto.getUsername().length() < 3 || userInfoDto.getUsername().length() > 20){
            throw new IllegalArgumentException("Username must be between 3 and 20 characters");
        }

        if(!StringUtils.hasText(userInfoDto.getPassword())){
            throw new IllegalArgumentException("Password cannot be empty");
        }

        if(userInfoDto.getPassword().length() < 8){
            throw new IllegalArgumentException("Password must be atleast 8 characters long");
        }

        if(!containNumbers(userInfoDto.getPassword()) || !containLetters(userInfoDto.getPassword())){
            throw new IllegalArgumentException("Password must contain both letters and numbers");
        }

        if(!StringUtils.hasText(userInfoDto.getEmail())){
            throw new IllegalArgumentException("Email cannot be empty");
        }

        if(!isValidEmail(userInfoDto.getEmail())){
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    private static Boolean containNumbers(String pw){
        return pw.chars().anyMatch(Character::isDigit);
    }

    private static Boolean containLetters(String pw){
        return pw.chars().anyMatch(Character::isLetter);
    }

    private static Boolean isValidEmail(String email){
        return email.matches("^[A-Za-z0-9+_,-]+@[A-Za-z0-9+_,-]+\\.[A-Za-z]{2,}$");
    }
}
