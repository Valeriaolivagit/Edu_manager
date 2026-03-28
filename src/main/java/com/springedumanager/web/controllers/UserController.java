package com.springedumanager.web.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springedumanager.web.dtos.UserDto;
import com.springedumanager.web.services.UserService;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    public UserController(UserService _service) {
        this.service = _service;
    }

    @GetMapping()
    public String getUsers(Model model) {
        // debemos conectar al servicio + buscar a los usuarios

        List<UserDto> users = this.service.findUsers();
        // retornar los usuarios al front
        model.addAttribute("users", users);

        return "users";
    }
}
