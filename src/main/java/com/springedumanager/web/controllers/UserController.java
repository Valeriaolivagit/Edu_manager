package com.springedumanager.web.controllers;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.springedumanager.web.dtos.UserDto;
import com.springedumanager.web.services.UserService;

/**
 * Controlador encargado de gestionar las operaciones CRUD
 * y la lógica de presentación relacionadas con la entidad User.
 * 
 * Este controlador permite realizar las siguientes acciones:
 * - Listado y filtrado de usuarios(estudiantes) existentes.
 * - Creación de nuevos usuarios(estudiantes).
 * - Edición y eliminación de usuarios(estudiantes) en el sistema.
 * 
 * Solo los usuarios con rol de administrador pueden
 * gestionar(registrar, editar y eliminar) los usuarios del sistema.
 *
 * @author Valeria Oliva Valdes
 * @version 1.0
 */
@Controller
@RequestMapping("/users")
public class UserController {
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
    public UserController(UserService _service) {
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
     * Los usuarios obtenidos y el valor del filtro son agregados al modelo
     * para ser enviados a la vista, en donde se mostrará el listado de usuarios.
     * 
     * @param filter parámetro opcional utilizado para filtrar los usuarios
     *               según el criterio de búsqueda.
     * @param model  objeto utilizado para enviar datos desde el controlador
     *               hacia la vista.
     * @return nombre de la vista que muestra el listado de usuarios("/list")
     */
    @GetMapping()
    public String getUsers(@RequestParam(required = false) String filter, Model model) {
        List<UserDto> users = this.service.findUsers(filter);

        model.addAttribute("users", users);
        model.addAttribute("filter", filter);

        return "users/list";
    }

    /**
     * Procesa la solicitud POST del formulario de edición
     * de usuarios.
     * 
     * Este método recibe los datos ingresados en el formulario
     * de edición de usuarios y verifica si el correo electrónico
     * ingresado corresponde al mismo usuario que se está editando.
     * 
     * Si el correo se mantiene o no se encuentra registrado por otro
     * usuario en la base de datos, procede a guardar los cambios
     * llamando al servicio correspondiente. En caso contrario,
     * retorna al formulario de edición con un mensaje de error.
     * 
     * Finalmente, si la operación se realiza correctamente, redirige
     * al administrador al listado de usuarios.
     * 
     * @param user   objeto {@code UserDto} que contiene los datos ingresados
     *               en el formulario de edición de usuarios.
     * @param result objeto que contiene el resultado de las validaciones
     *               realizadas sobre el formulario.
     * @param model  objeto utilizado para enviar datos desde el controlador
     *               hacia la vista.
     * @return redirecciona a la vista que contiene el listado de usuarios.
     */
    @PostMapping("/save")
    @PreAuthorize("hasRole('ADMIN')")
    public String setUser(@ModelAttribute("user") UserDto user, BindingResult result, Model model) {
        UserDto existingUser = this.service.getUserById(user.getId());

        if (!user.getEmail().equals(existingUser.getEmail())) {
            if (this.service.existsByEmail(user.getEmail())) {
                result.rejectValue("email", null, "⚠️ Este correo electrónico ya se encuentra en uso.");
            }
        }

        if (result.hasErrors()) {
            model.addAttribute("errorEmail", result.getFieldError("email").getDefaultMessage());
            return "register";
        }

        this.service.saveUser(user);

        return "redirect:/users";
    }

    /**
     * Procesa la solicitud GET para mostrar el formulario
     * de edición de usuarios.
     * 
     * Este método obtiene la información del usuario a editar
     * desde la base de datos, mediante el servicio
     * correspondiente utilizando el identificador del usuario.
     * 
     * Posteriormente, el usuario obtenido se agrega al modelo para
     * ser enviado a la vista que contiene el formulario de edición
     * de usuarios.
     * 
     * @param id    identificador único del usuario que se desea editar.
     * @param model objeto utilizado para enviar datos desde el controlador
     *              hacia la vista.
     * @return nombre de la vista que contiene el formulario de
     *         edición de usuarios ("register").
     */
    @GetMapping("/edit")
    @PreAuthorize("hasRole('ADMIN')")
    public String editUser(@RequestParam Long id, Model model) {
        UserDto user = this.service.getUserById(id);

        model.addAttribute("user", user);

        return "register";
    }

    /**
     * Procesa la solicitud POST para eliminar un usuario.
     * 
     * Este método recibe el identificador del usuario y llama al
     * servicio correspondiente para realizar la eliminación en la
     * base de datos.
     * 
     * Una vez completada la operación, redirige al administrador
     * al listado de usuarios.
     * 
     * @param id    identificador único del usuario que se desea eliminar.
     * @return redirección al listado de usuarios.
     */
    @PostMapping("/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteUser(@RequestParam Long id) {
        this.service.deleteUser(id);

        return "redirect:/users";
    }
}
