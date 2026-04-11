package com.springedumanager.web.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.springedumanager.web.dtos.CourseDto;
import com.springedumanager.web.entities.Course;
import com.springedumanager.web.repositories.CourseRepository;

/**
 * Servicio utilizado para gestionar las operaciones
 * relacionadas con los cursos dentro del sistema.
 * 
 * Esta clase implementa la interfaz {@code CourseService}
 * y define la lógica necesaria para listar, registrar,
 * obtener y eliminar cursos.
 * 
 * Utiliza el repositorio correspondiente para realizar
 * las operaciones de acceso a datos.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
@Service
public class CourseServiceImpl implements CourseService {
    /**
     * Repositorio utilizado para acceder a la
     * información de los cursos en la base de datos.
     */
    private final CourseRepository repository;

    /**
     * Constructor que permite inicializar el repositorio de cursos
     * mediante la inyección de dependencias.
     * 
     * @param _repository repositorio utilizado para gestionar las operaciones
     *                    relacionadas con los cursos.
     */
    public CourseServiceImpl(CourseRepository _repository) {
        this.repository = _repository;
    }

    /**
     * Obtiene el listado de cursos registrados en la base de datos.
     * 
     * Este método consulta los cursos almacenados en la base de datos
     * mediante el repositorio correspondiente. Si se proporciona un valor,
     * en el parámetro de búsqueda, se retornarán únicamente los cursos cuyo
     * nombre contenga dicho valor.
     * 
     * Posteriormente, los cursos obtenidos se transforman en objetos
     * {@code CourseDto} para ser utilizados en las capas superiores
     * de la aplicación.
     * 
     * @param value parámetro opcional utilizado para filtrar los cursos
     *              por nombre.
     * @return lista de objetos {@code CourseDto} que representan los
     *         cursos encontrados.
     */
    @Override
    public List<CourseDto> findCourses(String value) {
        List<Course> courses;

        if (value == null || value.isEmpty()) {
            courses = this.repository.findAll();
        } else {
            courses = this.repository.findByNameContaining(value);
        }

        return courses.stream()
                .map(course -> new CourseDto(course.getId(), course.getName(), course.getDescription(),
                        course.getDuration(), course.getCreationDate(), course.getActive()))
                .collect(Collectors.toList());
    }

    /**
     * Registra o actualiza un curso en la base de datos.
     * 
     * Este método recibe la información de un curso en formato
     * {@code CourseDto} y crea la instancia de la entidad 
     * {@code Course} con los datos correspondientes.
     * 
     * Si el objeto recibido contiene un identificador, se considera
     * una actualización de un curso existente. En caso contrario,
     * se registra un nuevo curso en la base de datos.
     * 
     * Finalmente, el curso es persistido mediante el repositorio
     * correspondiente.
     * 
     * @param _course objeto {@code CourseDto} que contiene los datos
     *               del curso a registrar o actualizar.
     */
    @Override
    public void saveCourse(CourseDto _course) {
        Course course = new Course();

        if (_course.getId() != null) {
            course.setId(_course.getId());
        }

        course.setName(_course.getName());
        course.setDescription(_course.getDescription());
        course.setDuration(_course.getDuration());
        course.setActive(course.getActive());

        this.repository.save(course);
    }

    /**
     * Obtiene el curso a partir del identificador único.
     * 
     * Este método consulta al repositorio para buscar el curso
     * asociado al identificador indicado. Si el curso existe, 
     * se transforma en un objeto {@code CourseDto} para ser 
     * utilizado en la capa de presentación.
     * 
     * En caso de que no exista un curso con el identificador
     * proporcionado, el método retorna {@code null}.
     * 
     * @param id identificador único del curso a buscar.
     * @return objeto {@code CourseDto} que contiene la información
     *         del curso encontrado, o {@code null} si no existe.
     */
    @Override
    public CourseDto getCourseById(Long id) {
        Course courseFound = this.repository.findById(id).orElse(null);

        if (courseFound == null)
            return null;

        return new CourseDto(courseFound.getId(), courseFound.getName(), courseFound.getDescription(),
                courseFound.getDuration(), courseFound.getCreationDate(), courseFound.getActive());
    }

    /**
     * Elimina un curso de la base de datos
     * 
     * Este método recibe el identificador único del curso 
     * y utliza el repositorio correspondiente para eliminar
     * el registro asociado en la base de datos.
     * 
     * @param id identificador del curso que se desea eliminar.
     */
    @Override
    public void deleteCourse(Long id) {
        this.repository.deleteById(id);
    }
}
