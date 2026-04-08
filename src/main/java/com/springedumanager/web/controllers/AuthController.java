package com.springedumanager.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.springedumanager.web.dtos.UserDto;
import com.springedumanager.web.services.UserService;

@Controller
public class AuthController {
      private final UserService service;

    public AuthController(UserService _service) {
        this.service = _service;
    }
    
    @GetMapping("/login")
    public String returnLoginForm() {
        return "login";
    }

    @GetMapping("/register")
    public String returnRegisterForm(Model model) {
        model.addAttribute("user", new UserDto());

        return "register";
    }

    @PostMapping("/register")
    public String register (@ModelAttribute UserDto user) {
        this.service.register(user);

        return "redirect:/login";
    }


}
