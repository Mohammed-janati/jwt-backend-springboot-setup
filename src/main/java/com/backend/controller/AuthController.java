package com.backend.controller;

import com.backend.Entity.user;
import com.backend.dto.loginDto;
import com.backend.jwtUtils.utils;
import com.backend.repository.userRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Auth")
public class AuthController {

    @Autowired
    private userRepo repo;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private utils jwt;

    private final PasswordEncoder passwordEncoder;


    public AuthController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody user user) {
    var x=com.backend.Entity.user.builder()
        .username(user.getUsername())
        .password(passwordEncoder.encode(user.getPassword()))
        .phone(user.getPhone()).build();
repo.save(x);
        return new ResponseEntity<>("Successfully registered", HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody loginDto user) {
        Authentication auth= authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.username(), user.password()));

            var token=jwt.generateToken(auth.getName());
        return ResponseEntity.ok().body(token);
    }
}
