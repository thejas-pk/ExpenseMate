package com.expensetracker.Expense.Tracker.services;

import com.expensetracker.Expense.Tracker.entities.UserInfo;
import com.expensetracker.Expense.Tracker.models.UserInfoDto;
import com.expensetracker.Expense.Tracker.repos.UserRepository;
import com.expensetracker.Expense.Tracker.utils.ValidationUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;

@Component // Generic utility or helper classes(identical to @Service)
@AllArgsConstructor
@Data
public class UserDetailsServiceImp implements UserDetailsService {

    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    private static final Logger log = LoggerFactory.getLogger(UserDetailsServiceImp.class);

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.debug("Entering in loadByUsername Method....");
        UserInfo userInfo = userRepository.findByUsername(username)
                .orElseThrow(()->{
                    log.error("Username not found: " + username);
                    return new UsernameNotFoundException("Could not find user: " + username);
                });
        log.info("User Authenticated Successfully !!!");
        return new CustomUserDetails(userInfo);
    }

    public UserInfo checkIfUserAlreadyExist(UserInfoDto userInfoDto){
        return userRepository.findByUsername(userInfoDto.getUsername()).orElse(null);
    }

    public Boolean signupUser(UserInfoDto userInfoDto) {
        ValidationUtil.validateUserAttributes(userInfoDto);
        if(Objects.nonNull(checkIfUserAlreadyExist(userInfoDto))){
            return false;
        }
        userInfoDto.setPassword(passwordEncoder.encode(userInfoDto.getPassword()));
        String userId = UUID.randomUUID().toString();
        userRepository.save(new UserInfo(userId, userInfoDto.getUsername(), userInfoDto.getPassword(), new HashSet<>()));
        return true;
    }
}