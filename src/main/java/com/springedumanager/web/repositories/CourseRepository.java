package com.springedumanager.web.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springedumanager.web.entities.Course;

public interface CourseRepository extends JpaRepository <Course, Long>{
    
}
