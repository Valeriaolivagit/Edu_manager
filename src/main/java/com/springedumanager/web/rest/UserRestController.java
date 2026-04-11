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

import com.springedumanager.web.dtos.UserDto;
import com.springedumanager.web.services.UserService;

/**
 * Controlador REST encargado de gestionar las operaciones
 * relacionadas con los usuarios.
 * 
 * Este controlador permite realizar las siguientes acciones
 * a través de endpoints de la API:
 * - Listar y filtrar usuarios existentes.
 * - Crear nuevos usuarios.
 * - Editar usuarios registrados en el sistema.
 * - Eliminar usuarios en el sistema.
 * 
 * Utilizando anotaciones de Spring para exponer servicios
 * REST que interactúan con la capa de servicio y el repositorio
 * de datos.
 *
 * @author Valeria Oliva Valdes
 * @version 1.0
 */
@RestController
@RequestMapping("api/users")
public class UserRestController {
    /**
     * Servicio encargado de gestionar la lógica
     * relacionada a los usuarios del sistema.
     */
    private final UserService service;

    /**
     * Constructor que permite inicializar el servicio de usuarios
     * mediante la inyección de dependencias.
     * 
     * @param _service servicio utilizado para gestionar las operaciones
     *                 relacionadas con los usuarios.
     */
    public UserRestController(UserService _service) {
        this.service = _service;
    }

    /**
     * Procesa la solicitud GET para mostrar el listado de usuarios.
     * 
     * Este método obtiene los usuarios registrados en la base de datos
     * mediante el servicio correspondiente. Si se proporciona un valor,
     * en el parámetro de filtro, se retornarán únicamente los usuarios que
     * coincidan con dicho criterio.
     * 
     * @param filter parámetro opcional utilizado para filtrar los usuarios
     *               según el criterio de búsqueda.
     * @return lista de usuarios que cumplen con el criterio de búsqueda
     *         representados mediante objetos UserDto.
     */
    @GetMapping
    public List<UserDto> getUsers(@RequestParam(required = false) String filter) {
        List<UserDto> users = this.service.findUsers(filter);

        return users;
    }

    /**
     * Procesa la solicitud GET para obtener un usuario según
     * el identificador indicado.
     * 
     * @param id identificador único del usuario.
     * @return objeto UserDto que representa el usuario
     *         asociado al identificador indicado.
     */
    @GetMapping("/{id}")
    public UserDto findById(@PathVariable Long id) {
        UserDto user = this.service.getUserById(id);

        return user;
    }

    /**
     * Procesa la solicitud POST para crear un nuevo usuario.
     * 
     * Recibe la información de un usuario en formato {@code UserDto}
     * y lo registra en la base de datos mediante el servicio correspondiente.
     * 
     * @param user objeto {@code UserDto} que contiene la
     *               información del usuario a registrar.
     * @return objeto {@code UserDto} correspondiente al usuario
     *         registrado en la base de datos.
     */
    @PostMapping
    public UserDto createUser(@RequestBody UserDto user) {
        this.service.saveUser(user);

        return this.service.findByEmail(user.getEmail());
    }

    /**
     * Procesa la solicitud PUT para actualizar un usuario.
     * 
     * Recibe la información de un usuario en formato {@code UserDto}
     * y, mediante el servicio correspondiente, realiza la modificación
     * del usuario asociado al identificador indicado.
     * 
     * @param id     identificador único del usuario que se desea actualizar.
     * @param user objeto {@code UserDto} que contiene la
     *               información actualizada del usuario.
     * @return objeto {@code UserDto} correspondiente al usuario
     *         actualizado en la base de datos.
     */
    @PutMapping("/{id}")
    public UserDto editUser(@PathVariable Long id, @RequestBody UserDto user) {
        user.setId(id);
        this.service.saveUser(user);

        return this.service.getUserById(id);
    }

    /**
     * Procesa la solicitud DELETE para eliminar un usuario.
     * 
     * El método recibe el identificador del usuario y utiliza el
     * servicio correspondiente para eliminar el registro asociado
     * en la base de datos.
     * 
     * @param id identificador único del usuario que se desea eliminar.
     */
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        this.service.deleteUser(id);
    }
}
