package com.springedumanager.web.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad que representa la información de un usuario.
 * 
 * Contiene los atributos que describen a un usuario y que
 * se encuentran mapeados a los campos de la tabla {@code users}
 * en la base de datos.
 * 
 * Es utilizada por JPA para gestionar la persistencia de
 * los datos relacionados con los usuarios.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
@Entity
@Table(name = "users")
public class User {
    /**
     * Identificador único del usuario.
     * 
     * Se genera automáticamente mediante la estrategia
     * {@code GenerationType.IDENTITY}
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
     * Correo electrónico del usuario.
     * 
     * La anotación {@code @Column} define el correo
     * electrónico como una columna de valor único
     * en la base de datos.
     * 
     * El atributo {@code nullable = false} evita que este
     * valor sea nulo.
     */
    @Column(unique = true, nullable = false)
    private String email;
    /**
     * Contraseña del usuario.
     */
    private String password;
    /**
     * Rol asignado al usuario dentro
     * del sistema.
     */
    private String role;

    /**
     * Constructor vacío de la entidad user,
     * requerido por JPA.
     */
    public User() {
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
     * Establece el identificador único del usuario.
     * 
     * @param id identificador único del usuario.
     */
    public void setId(Long id) {
        this.id = id;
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
     * Establece elnombre del usuario.
     * 
     * @param firstName nombre del usuario.
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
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
     * Establece el apellido del usuario.
     * 
     * @param lastName apellido del usuario.
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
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
     * @return rol asignado al usuario.
     */
    public String getRole() {
        return role;
    }

    /**
     * Establece el rol del usuario.
     * @param role rol asignado al usuario.
     */
    public void setRole(String role) {
        this.role = role;
    }
}
