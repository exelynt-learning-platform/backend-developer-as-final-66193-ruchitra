package com.exelynt.resourcebooking.controller;

import com.exelynt.resourcebooking.dto.LoginRequest;
import com.exelynt.resourcebooking.dto.LoginResponse;
import com.exelynt.resourcebooking.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}