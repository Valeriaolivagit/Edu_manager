package com.springedumanager.web.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springedumanager.web.dtos.CourseDto;
import com.springedumanager.web.services.CourseService;

@Controller
@RequestMapping("/courses")
public class CourseController {
     private final CourseService service;

    public CourseController(CourseService _service) {
        this.service = _service;
    }

     @GetMapping()
    public String getUsers(Model model) {
        // debemos conectar al servicio + buscar a los usuarios

        List<CourseDto> courses = this.service.findCourses();
        // retornar los usuarios al front
        model.addAttribute("courses", courses);

        return "courses";
    }
}

