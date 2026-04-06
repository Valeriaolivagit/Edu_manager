package com.springedumanager.web.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    public String getUsers(@RequestParam(required = false) String filter, Model model) {
        // debemos conectar al servicio + buscar a los usuarios

        List<UserDto> users = this.service.findUsers(filter);

        model.addAttribute("users", users);
        model.addAttribute("filter", filter);

        return "users/list";
    }

    @GetMapping("/new")
    public String getUserForm(Model model) {
        UserDto user = new UserDto();

        model.addAttribute("user", user);

        return "/users/formUser";
    }

    @PostMapping("/save")
    public String setUser(@ModelAttribute UserDto user) {
        this.service.saveUser(user);

        return "redirect:/users";
    }

    @GetMapping("/edit/{id}")
    public String getMethodName(@PathVariable Long id, Model model) {
        UserDto user = this.service.getUserById(id);

        model.addAttribute("user", user);

        return "/users/formUser";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam Long id, Model model) {
        this.service.deleteUser(id);

        return "redirect:/users";
    }

}
