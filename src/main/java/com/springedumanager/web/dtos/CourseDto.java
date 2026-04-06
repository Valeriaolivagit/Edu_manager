package com.springedumanager.web.dtos;

public class CourseDto {
    private Long id;
    private String name;
    private String description;
    private int duration;
    private String creation_date;
    private boolean active;
    
    public CourseDto() {
    }

    public CourseDto(Long id, String name, String description, int duration, String creation_date, boolean active) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.duration = duration;
        this.creation_date = creation_date;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getDuration() {
        return duration;
    }

    public String getCreation_date() {
        return creation_date;
    }

    public boolean isActive() {
        return active;
    }    

}
