package com.expensetracker.Expense.Tracker.services;

import com.expensetracker.Expense.Tracker.entities.RefreshToken;
import com.expensetracker.Expense.Tracker.entities.UserInfo;
import com.expensetracker.Expense.Tracker.repos.RefreshTokenRepository;
import com.expensetracker.Expense.Tracker.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private UserRepository userRepository;

    public RefreshToken createRefreshToken(String username){
        UserInfo userInfoExtracted = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found with username : " + username));
        RefreshToken refreshToken = RefreshToken
                .builder()
                .userInfo(userInfoExtracted)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(6000000))
                .build();
        return refreshTokenRepository.save(refreshToken);
    }

    public Optional<RefreshToken> findByToken(String token){
        return refreshTokenRepository.findByToken(token);
    }

    public RefreshToken validateRefreshToken(RefreshToken token){
        if(token.getExpiryDate().compareTo(Instant.now())<0){
            refreshTokenRepository.delete(token);
            throw new RuntimeException(token.getToken() + "- Refresh Token is being expired");
        }
        return token;
    }
}
