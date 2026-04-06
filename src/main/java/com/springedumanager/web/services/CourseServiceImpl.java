package com.springedumanager.web.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.springedumanager.web.dtos.CourseDto;
import com.springedumanager.web.entities.Course;
import com.springedumanager.web.repositories.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository repository;

    public CourseServiceImpl(CourseRepository _repository) {
        this.repository = _repository;
    }

    @Override
    public List<CourseDto> findCourses() {
        List<Course> courses;
        courses = this.repository.findAll();

        return courses.stream()
                .map(course -> new CourseDto(course.getId(), course.getName(), course.getDescription(),
                        course.getDuration(), course.getCreation_date(), course.isActive()))
                .collect(Collectors.toList());
    }
}
