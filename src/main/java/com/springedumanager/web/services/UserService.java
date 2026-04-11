package com.springedumanager.web.services;

import java.util.List;

import com.springedumanager.web.dtos.UserDto;

/**
 * Interfaz utilizada para gestionar las operaciones
 * relacionadas con los usuarios dentro del sistema.
 * 
 * Define los métodos necesarios para listar, registrar,
 * obtener y eliminar usuarios.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
public interface UserService {
      /**
       * Obtiene la lista de usuarios registrados.
       * 
       * Si se proporciona un valor en el parámetro de
       * búsqueda, el método retorna únicamente los usuarios
       * que coincidan con el criterio indicado.
       * 
       * @param value parámetro opcional utilizado para filtrar
       *              los usuarios según su nombre.
       * @return lista de objetos {@code UserDto} que representan
       *         los usuarios encontrados.
       */
      public List<UserDto> findUsers(String value);

      /**
       * Método utilizado para registrar o actualizar
       * un usuario.
       * 
       * @param user objeto {@code UserDto} que contiene la
       *             información del usuario a registrar o actualizar.
       */
      void saveUser(UserDto user);

      /**
       * Método utilizado para obtener un usuario a través
       * de su identificador único.
       * 
       * @param id identificador único del usuario.
       * @return objeto {@code UserDto} que contiene la
       *         información del usuario.
       */
      UserDto getUserById(Long id);

      /**
       * Método utilizado para eliminar un usuario.
       * 
       * @param id identificador único del usuario a eliminar.
       */
      void deleteUser(Long id);

      /**
       * Método utilizado para obtener un usuario a
       * través del correo electrónico.
       * 
       * @param email correo electrónico del usuario a obtener.
       * @return objeto {@code UserDto} que contiene la
       *         información del usuario encontrado.
       */
      UserDto findByEmail(String email);

      /**
       * Método utilizado para verificar si el correo
       * electrónico se encuentra registrado en la base
       * de datos.
       * 
       * @param email correo electrónico a verificar.
       * @return {@code true} si el correo electrónico está
       *         registrado en la base de datos,
       *         {@code false} en caso contrario.
       */
      boolean existsByEmail(String email);
}
