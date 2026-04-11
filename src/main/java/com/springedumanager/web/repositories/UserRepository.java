package com.springedumanager.web.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springedumanager.web.entities.User;
/**
 * Repositorio encargado de gestionar el acceso a los
 * datos de la entidad {@code User}.
 * 
 * Extiende a {@code JPARepository}, lo que permite utilizar
 * operaciones CRUD y consultas derivadas proporcionadas
 * por Spring Data JPA.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
public interface UserRepository extends JpaRepository<User, Long> {
    
      /**
       * Busca usuarios cuyo nombre contenga el valor indicado.
       * 
       * @param value texto utilizado para filtrar los nombres
       *               de los usuarios
       * @return lista de usuarios cuyo nombre contiene el valor
       *         proporcionado.
       */
      List<User> findByFirstNameContaining(String value);

      /**
       * Busca al usuario asociado al correo electrónico indicado.
       * 
       * @param email correo electrónico del usuario.
       * @return {@code Optional} que contiene el usuario 
       *          asociado al correo electrónico indicado, o vacío 
       *          si no existe.
       */
      Optional<User> findByEmail(String email);

      /**
       * Verifica si el correo electrónico indicado se encuentra 
       * registrado en la base de datos.
       * 
       * @param email correo electrónico a verificar.
       * @return {@code true} si el correo electrónico se encuentra 
       *         registrado en la base de datos; {@code false} en caso
       *         contrario.
       * 
       */
      boolean existsByEmail(String email);
}
