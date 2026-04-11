package com.springedumanager.web.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springedumanager.web.entities.Course;

/**
 * Repositorio encargado de gestionar el acceso a los
 * datos de la entidad {@code Course}.
 * 
 * Extiende a {@code JPARepository}, lo que permite utilizar
 * operaciones CRUD y consultas derivadas proporcionadas
 * por Spring Data JPA.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
public interface CourseRepository extends JpaRepository<Course, Long> {

     /**
      * Busca cursos cuyo nombre contenga el valor indicado.
      * 
      * @param value texto utilizado para filtrar los nombres
      *              de los cursos.
      * @return lista de cursos cuyo nombre contiene el valor
      *         proporcionado.
      */
     List<Course> findByNameContaining(String value);

}
