package com.springedumanager.web.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.springedumanager.web.dtos.UserDto;
import com.springedumanager.web.services.UserService;

/**
 * Controlador encargado de gestionar el registro, ingreso
 * y autenticación de los usuarios dentro de la aplicación.
 * 
 * Maneja las solicitudes relacionadas a:
 * - Visualización del formulario de registro.
 * - Visualización del formulario de inicio de sesión.
 * - Registro de usuarios en el sistema.
 * 
 * Las operaciones se realizan utilizando el servicio de usuarios,
 * el cual contiene la lógica de negocio necesaria para la gestión
 * de cuentas.
 *
 * @author Valeria Oliva Valdes
 * @version 1.0
 */
@Controller
public class AuthController {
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
     * relacionadas con los usuarios.
     */
    public AuthController(UserService _service) {
        this.service = _service;
    }

    /**
     * Maneja las solicitudes GET para acceder al formulario
     * de autenticación de usuarios.
     * 
     * Este método redirige al usuario a la vista que contiene
     * el formulario de inicio de sesión de la aplicación.
     * 
     * @return nombre de la vista que contiene el formulario de 
     *         inicio de sesión ("login").
     */
    @GetMapping("/login")
    public String returnLoginForm() {
        return "login";
    }

    /**
     * Maneja las solicitudes GET para acceder al formulario
     * de registro de nuevos usuarios.
     * 
     * Este método agrega un objeto UserDto al modelo para que
     * el formulario pueda vincular los datos ingresados por el usuario.
     * Luego retorna la vista correspondiente al formulario de registro.
     * 
     * @param model objeto utilizado para enviar datos desde el controlador
     *              hacia la vista.
     * @return nombre de la vista que contiene el formulario de 
     *         registro ("register").
     */
    @GetMapping("/register")
    public String returnRegisterForm(Model model) {
        model.addAttribute("user", new UserDto());

        return "register";
    }

    /**
     * Procesa la solicitud POST del formulario de registro de usuarios.
     * 
     * Este método recibe los datos ingresados en el formulario.
     * Primero válida si el correo electrónico ingresado se
     * encuentra en la base de datos. En caso de que el correo exista
     * se agrega un mensaje de error al resultado de la validación, y 
     * luego retorna al usuario a la página de registro.
     * 
     * Si no existen errores de validación, procede a registrar
     * el nuevo usuario mediante el servicio correspondiente. 
     * 
     * Posteriormente, válida si existe una sesión autenticada. Si
     * el usuario ya está autenticado, redirige al listado de usuarios.
     * En caso contrario, redirige al formulario de inicio de sesión.
     * 
     * @param user objeto {@code UserDto} que contiene los datos ingresados
     *              en el formulario de registro.
     * @param result objeto que contiene el resultado de las validaciones 
     *              realizadas sobre el formulario.
     * @param authentication objeto que representa la autenticación actual 
     *              del usuario en el sistema.
     * @return redirección a la vista de usuarios si la sesión está activa, 
     *          o al formulario de inicio de sesión en caso contrario.
     */
    @PostMapping("/register")
    public String register(@ModelAttribute("user") UserDto user, BindingResult result, Authentication authentication) {
        if (this.service.existsByEmail(user.getEmail())) {
            result.rejectValue("email", null, "⚠️ Este correo electrónico ya se encuentra en uso.");
        }

        if (result.hasErrors()) {
            return "register";
        }
        this.service.saveUser(user);

        if (authentication != null && authentication.isAuthenticated()) {
            return "redirect:/users";
        } else {
            return "redirect:/login";
        }
    }

}
