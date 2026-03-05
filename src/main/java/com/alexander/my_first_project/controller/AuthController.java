package com.alexander.my_first_project.controller;

import com.alexander.my_first_project.dto.AuthRequest;
import com.alexander.my_first_project.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin // Frontend ile konuşması için şart
public class AuthController {

    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
        // Kullanıcıyı doğrula
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        // Doğruysa Token üret ve dön
        return jwtService.generateToken(request.getUsername());
    }
}