package com.backend.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class chatController {
    @GetMapping("/hi")
    public String hi() {
        return "hi"+ SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
