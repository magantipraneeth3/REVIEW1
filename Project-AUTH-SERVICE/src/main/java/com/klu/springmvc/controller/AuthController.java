package com.klu.springmvc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.springmvc.dto.LoginRequest;
import com.klu.springmvc.dto.LoginResponse;
import com.klu.springmvc.entity.User;
import com.klu.springmvc.security.JwtService;
import com.klu.springmvc.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService,
                          JwtService jwtService) {

        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {

        User savedUser = userService.registerUser(user);
        
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        User user =
                userService.findByUsername(request.getUsername());

        if (user == null) {
            return ResponseEntity.status(401).build();
        }

        boolean passwordValid =
                userService.checkPassword(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!passwordValid) {
            return ResponseEntity.status(401).build();
        }

        String token =
                jwtService.generateToken(
                        user.getUsername(),
                        user.getRole()
                );

        LoginResponse response = new LoginResponse(
                token,
                user.getUsername(),
                user.getRole()
        );

        return ResponseEntity.ok(response);
    }
}