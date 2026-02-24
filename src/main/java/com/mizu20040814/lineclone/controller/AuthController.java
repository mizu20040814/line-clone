package com.mizu20040814.lineclone.controller;

import com.mizu20040814.lineclone.dto.request.LoginRequest;
import com.mizu20040814.lineclone.dto.request.RegisterRequest;
import com.mizu20040814.lineclone.dto.response.AuthResponse;
import com.mizu20040814.lineclone.entity.User;
import com.mizu20040814.lineclone.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Map<String,Object>> register(@RequestBody RegisterRequest request){
        User user = authService.register(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );
        return ResponseEntity.ok(Map.of(
                "id", user.getId(),
                "username",user.getUsername(),
                "email",user.getEmail()
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request){
        String token = authService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(AuthResponse.of(token));
    }

}
