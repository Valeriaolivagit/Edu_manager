package com.springedumanager.web.rest;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springedumanager.web.services.CourseService;
import com.springedumanager.web.dtos.CourseDto;

/**
 * Controlador REST encargado de gestionar las operaciones
 * relacionadas con los cursos.
 * 
 * Este controlador permite realizar las siguientes acciones
 * a través de endpoints de la API:
 * - Listar y filtrar cursos existentes.
 * - Crear nuevos cursos.
 * - Editar cursos registrados en el sistema.
 * - Eliminar cursos en el sistema.
 * 
 * Utilizando anotaciones de Spring para exponer servicios
 * REST que interactúan con la capa de servicio y el repositorio
 * de datos.
 *
 * @author Valeria Oliva Valdes
 * @version 1.0
 */
@RestController
@RequestMapping("api/courses")
public class CourseRestController {
    /**
     * Servicio encargado de gestionar la lógica
     * relacionada a los cursos del sistema.
     */
    private final CourseService service;

    /**
     * Constructor que permite inicializar el servicio de cursos
     * mediante la inyección de dependencias.
     * 
     * @param _service servicio utilizado para gestionar las operaciones
     *                 relacionadas con los cursos.
     */
    public CourseRestController(CourseService _service) {
        this.service = _service;
    }

    /**
     * Procesa la solicitud GET para mostrar el listado de cursos.
     * 
     * Este método obtiene los cursos registrados en la base de datos
     * mediante el servicio correspondiente. Si se proporciona un valor,
     * en el parámetro de filtro, se retornarán únicamente los cursos que
     * coincidan con dicho criterio.
     * 
     * @param filter parámetro opcional utilizado para filtrar los cursos
     *               según el criterio de búsqueda.
     * @return lista de cursos que cumplen con el criterio de búsqueda
     *         representados mediante objetos CourseDto.
     */
    @GetMapping
    public List<CourseDto> getCourses(@RequestParam(required = false) String filter) {
        List<CourseDto> courses = this.service.findCourses(filter);

        return courses;
    }

    /**
     * Procesa la solicitud GET para obtener un curso según
     * el identificador indicado.
     * 
     * @param id identificador único del curso.
     * @return objeto CourseDto que representa el curso
     *         asociado al identificador indicado.
     */
    @GetMapping("/{id}")
    public CourseDto findById(@PathVariable Long id) {
        CourseDto course = this.service.getCourseById(id);

        return course;
    }

    /**
     * Procesa la solicitud POST para crear un nuevo curso.
     * 
     * Recibe la información de un curso en formato {@code CourseDto}
     * y lo registra en la base de datos mediante el servicio correspondiente.
     * 
     * @param course objeto {@code CourseDto} que contiene la
     *               información del curso a registrar.
     * @return objeto {@code CourseDto} correspondiente al curso
     *         registrado en la base de datos.
     */
    @PostMapping
    public CourseDto createCourse(@RequestBody CourseDto course) {
        this.service.saveCourse(course);

        return course;
    }

    /**
     * Procesa la solicitud PUT para actualizar un curso.
     * 
     * Recibe la información de un curso en formato {@code CourseDto}
     * y, mediante el servicio correspondiente, realiza la modificación
     * del curso asociado al identificador indicado.
     * 
     * @param id     identificador único del curso que se desea actualizar.
     * @param course objeto {@code CourseDto} que contiene la
     *               información actualizada del curso.
     * @return objeto {@code CourseDto} correspondiente al curso
     *         actualizado en la base de datos.
     */
    @PutMapping("/{id}")
    public CourseDto editCourse(@PathVariable Long id, @RequestBody CourseDto course) {
        course.setId(id);
        this.service.saveCourse(course);

        return this.service.getCourseById(id);
    }

    /**
     * Procesa la solicitud DELETE para eliminar un curso.
     * 
     * El método recibe el identificador del curso y utiliza el
     * servicio correspondiente para eliminar el registro asociado
     * en la base de datos.
     * 
     * @param id identificador único del curso que se desea eliminar.
     */
    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
        this.service.deleteCourse(id);
    }

}
