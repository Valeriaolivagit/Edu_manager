package com.springedumanager.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controlador encargado de gestionar la página principal
 * del sistema.
 * 
 * Encargado de gestionar las peticiones a la raiz del sitio,
 * sirviendo como punto de inicio para la navegación del usuario.
 *
 * @author Valeria Oliva Valdes
 * @version 1.0
 */
@Controller
@RequestMapping("")
public class HomeController {
    /**
     * Renderiza la página de inicio.
     * 
     * @return El nombre de la vista {@code index} que será
     *         procesado por Thymeleaf.
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }

}
