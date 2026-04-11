package com.springedumanager.web.services;

import java.util.List;

import com.springedumanager.web.dtos.CourseDto;

/**
 * Interfaz utilizada para gestionar las operaciones 
 * relacionadas con los cursos dentro del sistema.
 * 
 * Define los métodos necesarios para listar, registrar,
 * obtener y eliminar cursos.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
public interface CourseService {
    /**
     * Obtiene la lista de cursos registrados.
     * 
     * Si se proporciona un valor en el parámetro de
     * búsqueda, el método retorna únicamente los cursos
     * que coincidan con el criterio indicado.
     * 
     * @param value parámetro opcional utilizado para filtrar
     *              los cursos según su nombre.
     * @return lista de objetos {@code CourseDto} que representan
     *         los cursos encontrados.
     */
    public List<CourseDto> findCourses(String value);

    /**
     * Método utilizado para registrar o actualizar un curso.
     * 
     * @param course objeto {@code CourseDto} que contiene la
     *               información del curso a registrar o actualizar.
     */
    void saveCourse(CourseDto course);

    /**
     * Método utilizado para obtener un curso a través
     * de su identificador único. 
     * 
     * @param id identificador único del curso
     * @return objeto {@code CourseDto} que contiene la
     *         información del curso.
     */
    CourseDto getCourseById(Long id);

    /**
     * Método utilizado para eliminar un curso.
     * 
     * @param id identificador único del curso que se 
     *           desea eliminar.
     */
    void deleteCourse(Long id);
}
