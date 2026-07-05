    package com.Umbra.TradingApp.common.user.controller;

    import com.Umbra.TradingApp.common.user.dto.LoginRequest;
    import com.Umbra.TradingApp.common.user.dto.LoginResponse;
    import com.Umbra.TradingApp.common.user.dto.RegisterUserRequest;
    import com.Umbra.TradingApp.common.user.dto.RegisterUserResponse;
    import com.Umbra.TradingApp.common.user.service.UserService;
    import jakarta.validation.Valid;
    import lombok.RequiredArgsConstructor;
    import org.springframework.security.core.Authentication;
    import org.springframework.security.core.context.SecurityContextHolder;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/users")
    @RequiredArgsConstructor
    public class UserController {

        private final UserService userService;

        @PostMapping("/register")
        public RegisterUserResponse registerUser(@Valid  @RequestBody RegisterUserRequest request){
            return userService.register(request);
        }

        @PostMapping("/login")
        public LoginResponse loginUser(@Valid @RequestBody LoginRequest request){
            return userService.login(request);
        }

        @GetMapping("/me")
        public String me(){
            Authentication authentication =
                    SecurityContextHolder
                            .getContext()
                            .getAuthentication();

            return authentication.getName();
        }   
    }
