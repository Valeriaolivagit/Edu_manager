package com.springedumanager.web.services;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.springedumanager.web.entities.User;
import com.springedumanager.web.repositories.UserRepository;

/**
 * Servicio utilizado para gestionar la autenticación de
 * los usuarios.
 * 
 * Implementa la interfaz {@code UserDetailsService} para
 * configurar las credenciales de acceso.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {
    /**
     * Repositorio encargado de gestionar las operaciones
     * de acceso a datos relacionado con los usuarios del sistema.
     * 
     * Mediante la anotación {@code Autowired} realiza
     * la inyección de dependencias del repositorio
     * de usuarios.
     */
    @Autowired
    private UserRepository userRepository;

    /**
     * Carga los datos de autenticación de un usuario a partir
     * de su nombre de usuario.
     * 
     * Este sistema el nombre de usuario corresponde al correo electrónico.
     * El método consulta el repositorio para obtener el usuario registrado
     * en la base de datos.
     * 
     * Si el usuario existe, crea y retorna un objeto {@code UserDetails} 
     * con el correo electronico, la contraseña encriptada y las
     * autoridades (roles) correspondientes. 
     * 
     * Si el usuario no es encontrado, lanza una excepción 
     * {@code UsernameNotFoundException}
     *  
     * @param username correo electrónico utilizado como
     *                  credencial de acceso al sistema.
     * @return objeto {@code UserDetails} con la información
     *         necesaria para la autenticación del usuario.
     * @throws UsernameNotFoundException si el usuario no existe. 
     *
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = this.userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Credenciales incorrectas"));

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole())));
    }
}
