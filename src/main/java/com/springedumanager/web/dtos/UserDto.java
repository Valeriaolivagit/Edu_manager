package com.springedumanager.web.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Clase DTO que representa la información de un usuario.
 * 
 * Esta clase se utiliza para transferir datos entre
 * la capa de servicios y la capa de presentación (vista),
 * evitando exponer directamente la entidad del modelo.
 * 
 * Contiene los atributos necesarios para la creación,
 * edición y visualización de usuarios(estudiantes) en la
 * aplicación.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
public class UserDto {
    /**
     * Identificador único de cada usuario.
     */
    private Long id;
    /**
     * Nombre del usuario.
     */
    private String firstName;
    /**
     * Apellido del usuario.
     */
    private String lastName;
    /**
     * Correo electrónico del usuario utilizado como
     * identificador para el inicio de sesión en el sistema.
     */
    private String email;
    /**
     * Contraseña del usuario.
     * 
     * Este atributo se utiliza únicamente para recibir datos
     * desde las solicitudes (WRITE_ONLY) y no se incluyen
     * en las respuestas JSON por motivos de seguridad.
     */
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    /**
     * Rol asignado al usuario.
     * 
     * Este campo se define como WRITE_ONLY para evitar que el
     * rol sea expuesto en las respuestas JSON.
     */
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String role;

    /**
     * Constructor vacío de la entidad UserDto.
     */
    public UserDto() {
    }

    /**
     * Constructor que permite inicializar los atributos de
     * del objeto UserDTO.
     * 
     * @param id        identificador único del usuario.
     * @param firstName nombre del usuario.
     * @param lastName  apellido del usuario.
     * @param email     correo electrónico del usuario.
     */
    public UserDto(Long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    /**
     * Obtiene el identificador único del usuario.
     * 
     * @return identificador único del usuario.
     */
    public Long getId() {
        return id;
    }

    /**
     * Obtiene el nombre del usuario.
     * 
     * @return nombre del usuario.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Obtiene el apellido del usuario.
     * 
     * @return apellido del usuario.
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Obtiene el correo electrónico del usuario.
     * 
     * @return correo electrónico del usuario.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el identificador único del usuario.
     * 
     * @param id identificador único del usuario.
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Establece el nombre del usuario.
     * 
     * @param firstName nombre del usuario.
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Establece el apellido del usuario.
     * 
     * @param lastName apellido del usuario.
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Establece el correo electrónico del usuario.
     * 
     * @param email correo electrónico del usuario.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Obtiene la contraseña del usuario.
     * 
     * @return contraseña del usuario.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Establece la contraseña del usuario.
     * 
     * @param password contraseña del usuario.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Obtiene el rol asignado al usuario.
     * 
     * @return rol asignado al usuario.
     */
    public String getRole() {
        return role;
    }

    /**
     *Establece el rol del usuario. 
     
     * @param role rol del usuario. 
     */
    public void setRole(String role) {
        this.role = role;
    }
}