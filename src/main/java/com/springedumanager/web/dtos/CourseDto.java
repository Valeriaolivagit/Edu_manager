package com.springedumanager.web.dtos;

import java.time.LocalDate;

/**
 * Clase DTO que representa la información de un curso.
 * 
 * Esta clase se utiliza para transferir datos entre
 * la capa de servicios y la capa de presentación (vista),
 * evitando exponer directamente la entidad del modelo.
 * 
 * Contiene los atributos necesarios para la creación,
 * edición y visualización de cursos en la aplicación.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
public class CourseDto {
    /**
     * Identificador único de cada curso.
     */
    private Long id;
    /**
     * Nombre del curso.
     */
    private String name;
    /**
     * Descripción del curso.
     */
    private String description;
    /**
     * Duración del curso expresada
     * en días.
     */
    private int duration;
    /**
     * Fecha de creación o registro del curso
     * en el sistema.
     */
    private LocalDate creationDate;
    /**
     * Estado del curso que indica
     * si se encuentra activo o inactivo.
     * 
     * True -> curso disponible en el sistema.
     * False -> curso deshabilitado o inactivo.
     */
    private Boolean active;

    /**
     * Constructor vacío de la entidad CourseDto.
     */
    public CourseDto() {
    }

    /**
     * Constructor que permite inicializar los atributos de
     * del objeto CourseDTO.
     * 
     * @param id           Identificador único de cada curso.
     * @param name         Nombre del curso.
     * @param description  Descripción del curso.
     * @param duration     Duración expresada en días del curso.
     * @param creationDate fecha de creación/registro del curso.
     * @param active       Estado del curso.
     */
    public CourseDto(Long id, String name, String description, int duration, LocalDate creationDate, Boolean active) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.duration = duration;
        this.creationDate = creationDate;
        this.active = active;
    }

    /**
     * Obtiene el identificador del curso.
     * 
     * @return identificador del curso.
     */
    public Long getId() {
        return id;
    }

    /**
     * Obtiene el nombre del curso.
     * 
     * @return nombre del curso.
     */
    public String getName() {
        return name;
    }

    /**
     * Obtiene la descripción del curso.
     * 
     * @return descripción del curso.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Obtiene la duración del curso.
     * 
     * @return duración del curso.
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Obtiene la fecha de creación/registro del curso.
     * 
     * @return fecha de creación/registro del curso.
     */
    public LocalDate getCreationDate() {
        return creationDate;
    }

    /**
     * Obtiene el estado del curso.
     * 
     * @return estado del curso.
     */
    public Boolean getActive() {
        return active;
    }

    /**
     * Establece el identificador del curso.
     * 
     * @param id identificador único del curso.
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Establece el nombre del curso.
     * 
     * @param name nombre del curso.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Establece la descripción del curso.
     * 
     * @param description descripción del curso.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Establece la duración del curso.
     * 
     * @param duration duración del curso.
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }

    /**
     * Establece la fecha de creación/registro del curso.
     * 
     * @param creationDate fecha de creación/registro del curso.
     */
    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * Establece el estado del curso.
     * 
     * @param active estado del curso.
     */
    public void setActive(Boolean active) {
        this.active = active;
    }
}
