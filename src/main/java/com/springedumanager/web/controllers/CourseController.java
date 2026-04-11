package com.springedumanager.web.controllers;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.springedumanager.web.dtos.CourseDto;
import com.springedumanager.web.services.CourseService;

/**
 * Controlador encargado de gestionar las operaciones CRUD
 * y la lógica de presentación relacionadas con la entidad Course.
 * 
 * Este controlador permite realizar las siguientes acciones:
 * - Listado y filtrado de cursos existentes.
 * - Creación de nuevos cursos.
 * - Edición y eliminación de cursos en el sistema.
 * 
 * Solo los usuarios con rol de administrador pueden
 * acceder y gestionar los cursos del sistema.
 *
 * @author Valeria Oliva Valdes
 * @version 1.0
 */
@Controller
@RequestMapping("/courses")
@PreAuthorize("hasRole('ADMIN')")
public class CourseController {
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
    public CourseController(CourseService _service) {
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
     * Los cursos obtenidos y el valor del filtro son agregados al modelo
     * para ser enviados a la vista, en donde se mostrará el listado de cursos.
     * 
     * @param filter parámetro opcional utilizado para filtrar los cursos
     *               según el criterio de búsqueda.
     * @param model  objeto utilizado para enviar datos desde el controlador
     *               hacia la vista.
     * @return nombre de la vista que muestra el listado de cursos("/courses-list")
     */
    @GetMapping()
    public String getCourses(@RequestParam(required = false) String filter, Model model) {
        List<CourseDto> courses = this.service.findCourses(filter);

        model.addAttribute("courses", courses);
        model.addAttribute("filter", filter);

        return "courses/courses-list";
    }

    /**
     * Procesa la solicitud POST del formulario de registro o
     * edición de cursos.
     * 
     * Este método recibe los datos ingresados en el formulario
     * registro de cursos, y determina si corresponde a la creación
     * de un nuevo registro o a la edición de uno existente.
     * 
     * En caso de ser un edición, se mantiene el atributo {@code active}
     * en {@code true}. Si corresponde a un nuevo registro, se establece
     * el valor del atributo {@code active} en {@code true}.
     * 
     * Posteriormente, se llama al servicio correspondiente para
     * guardar la información del curso en la base de datos, y redirige
     * al administrador a la vista del listado de cursos.
     * 
     * @param course objeto {@code CourseDto} que contiene los datos
     *               ingresados en el formulario de registro o edición de cursos.
     * @return redirecciona a la vista que muestra el listado de cursos.
     */
    @PostMapping("/saveCourse")
    public String saveCourse(@ModelAttribute CourseDto course) {
        if (course.getId() != null) {
            course.setActive(true);
        } else {
            if (course.getActive() == null) {
                course.setActive(true);
            }
        }

        this.service.saveCourse(course);

        return "redirect:/courses";
    }

    /**
     * Maneja las solicitudes GET para acceder al formulario
     * de registro de nuevos cursos.
     * 
     * Este método redirige al administrador a la vista que contiene
     * el formulario de registro de nuevos cursos.
     * 
     * @param model objeto utilizado para enviar datos desde el controlador
     *              hacia la vista.
     * @return nombre de la vista que contiene el formulario de
     *         registro de nuevos cursos ("courseForm").
     */
    @GetMapping("/addCourse")
    public String returnCourseForm(Model model) {
        model.addAttribute("course", new CourseDto());

        return "courses/courseForm";
    }

    /**
     * Procesa la solicitud GET para mostrar el formulario
     * de edición de cursos.
     * 
     * Este método obtiene la información del curso a editar
     * desde la base de datos, mediante el llamado del servicio
     * correspondiente utilizando el identificador del curso.
     * 
     * Posteriormente, el curso obtenido se agrega al modelo para
     * ser enviado a la vista que contiene el formulario de edición
     * de cursos.
     * 
     * @param id    identificador único del curso que se desea editar.
     * @param model objeto utilizado para enviar datos desde el controlador
     *              hacia la vista.
     * @return nombre de la vista que contiene el formulario de
     *         edición de cursos("courseForm").
     */
    @GetMapping("/editCourse")
    public String editCourse(@RequestParam Long id, Model model) {
        CourseDto course = this.service.getCourseById(id);

        model.addAttribute("course", course);

        return "courses/courseForm";
    }

    /**
     * Procesa la solicitud POST para eliminar un curso.
     * 
     * Este método recibe el identificador del curso y llama al
     * servicio correspondiente para realizar la eliminación en la
     * base de datos.
     * 
     * Una vez completada la operación, redirige al administrador
     * al listado de cursos.
     * 
     * @param id identificador único del curso que se desea eliminar.
     * @return redirecciona a la vista que contiene el listado de cursos.
     */
    @PostMapping("/deleteCourse")
    public String deleteCourse(@RequestParam Long id) {
        this.service.deleteCourse(id);

        return "redirect:/courses";
    }
}
