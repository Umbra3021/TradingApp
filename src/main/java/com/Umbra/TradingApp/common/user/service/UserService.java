package com.Umbra.TradingApp.common.user.service;


import com.Umbra.TradingApp.common.security.JwtService;
import com.Umbra.TradingApp.common.user.dto.LoginRequest;
import com.Umbra.TradingApp.common.user.dto.LoginResponse;
import com.Umbra.TradingApp.common.user.dto.RegisterUserRequest;
import com.Umbra.TradingApp.common.user.dto.RegisterUserResponse;
import com.Umbra.TradingApp.common.user.entity.UserEntity;
import com.Umbra.TradingApp.common.user.exception.InvalidUserNameorPasswordException;
import com.Umbra.TradingApp.common.user.exception.UserAlreadyExistsException;
import com.Umbra.TradingApp.common.user.repository.UserRepository;
import com.Umbra.TradingApp.common.wallet.entity.WalletEntity;
import com.Umbra.TradingApp.common.wallet.service.WalletService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final WalletService walletService;

    @Transactional
    public RegisterUserResponse register(RegisterUserRequest request){

        if(userRepository.existsByEmail(request.getEmail())){
            throw new UserAlreadyExistsException("Email already Exists");
        }
        UserEntity user = UserEntity.builder()
                .email(request.getEmail())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        UserEntity savedUser = userRepository.save(user);
        walletService.createWalletForUser(savedUser);

        return RegisterUserResponse.builder()
                .id(savedUser.getId().toString())
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .build();
    }

    public LoginResponse login(LoginRequest request){
        

        UserEntity user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidUserNameorPasswordException(
                                "Invalid Username or Password"));



        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){
            throw new InvalidUserNameorPasswordException("Invalid Username or Password");
        }

        String token = jwtService.generateToken(user);

        return LoginResponse.builder()
                .email(user.getEmail())
                .username(user.getUsername())
                .token(token)
                .message("Login Successfully")
                .build();
    }
}
