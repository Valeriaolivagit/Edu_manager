package com.springedumanager.web.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.springedumanager.web.dtos.UserDto;
import com.springedumanager.web.services.UserService;

/**
 * Controlador global encargado de gestionar la 
 * información común para todas las vistas de la aplicación,
 * como los datos del usuario autenticado en la sesión actual.
 *
 * @author Valeria Oliva Valdes
 * @version 1.0
 */
@ControllerAdvice
public class GlobalControllerAdvice {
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
    public GlobalControllerAdvice(UserService _service) {
        this.service = _service;
    }

    /**
     * Agrega al modelo global el nombre del usuario autenticado.
     * 
     * Este método verifica si existe una sesión activa mediante el
     * objeto {@code Authentication}. Si el usuario esta autenticado,
     * obtiene su información desde la base de datos a través del 
     * servicio de usuarios y retorna su nombre para ser utilizado
     * en las vistas de la aplicación.
     * 
     * Si no existe usuario autenticado, retorna {@code null}.
     * 
     * @param auth objeto {@code Authentication} que representa
     *             la autenticación actual del usuario.
     * @return nombre del usuario autenticado o {@code null} si
     *         no existe sesión activa.
     */
    @ModelAttribute("usuario")
    public String añadirUsuarioGlobal(Authentication auth) {
        if (auth != null && auth.isAuthenticated()) {
            UserDto user = this.service.findByEmail(auth.getName());
            return user.getFirstName();
        }
        return null;
    }
}
