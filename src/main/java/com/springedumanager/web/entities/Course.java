package com.springedumanager.web.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad que representa la información de un curso.
 * 
 * Contiene los atributos que describen a un curso y que
 * se encuentran mapeados a los campos de la tabla {@code courses}
 * en la base de datos.
 * 
 * Es utilizada por JPA para gestionar la persistencia de
 * los datos relacionados con los cursos.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
@Entity
@Table(name = "courses")
public class Course {
    /**
     * Identificador único de cada curso.
     * 
     * Se genera automáticamente mediante la estrategia
     * {@code GenerationType.IDENTITY}
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
     * Duración expresada en días del curso.
     */
    private int duration;
    /**
     * Fecha de creación o registro del curso.
     * 
     * La anotación {@code @Column} define el nombre de la
     * columna en la base de datos usando la nomenclatura
     * snake_case.
     * 
     * El atributo {@code updatable = false} evita que este
     * valor sea modificado despues de su creación.
     */
    @Column(name = "creation_date", updatable = false)
    private LocalDate creationDate = LocalDate.now();
    /**
     * Estado del curso que indica
     * si se encuentra activo o inactivo.
     * 
     * True -> curso disponible en el sistema.
     * False -> curso deshabilitado o inactivo.
     */
    private Boolean active = true;

    /**
     * Constructor vacío de la entidad Course, 
     * requerido por JPA.
     */
    public Course() {
    }

    /**
     * Obtiene el identificador único del curso.
     * 
     * @return identificador único del curso.
     */
    public Long getId() {
        return id;
    }

    /**
     * Establece el identificador único del curso.
     * 
     * @param id identificador único del curso.
     */
    public void setId(Long id) {
        this.id = id;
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
     * Establece el nombre del curso.
     * 
     * @param name nombre del curso.
     */
    public void setName(String name) {
        this.name = name;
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
     * Establece la descripción del curso.
     * 
     * @param description descripción del curso.
     */
    public void setDescription(String description) {
        this.description = description;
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
     * Establece la duración del curso.
     * 
     * @param duration duración del curso.
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }

    /**
     * Obtiene la fecha de creación del curso.
     * 
     * @return fecha de creación del curso.
     */
    public LocalDate getCreationDate() {
        return creationDate;
    }

    /**
     * Establece la fecha de creación del curso.
     * 
     * @param creationDate fecha de creación del curso.
     */
    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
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
     * Establece el estado del curso.
     * 
     * @param active estado del curso.
     */
    public void setActive(Boolean active) {
        this.active = active;
    }

}
