package com.springedumanager.web.services;

import java.util.List;

import com.springedumanager.web.dtos.CourseDto;

public interface CourseService {
    public List<CourseDto> findCourses();

}
