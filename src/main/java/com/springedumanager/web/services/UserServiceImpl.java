package com.springedumanager.web.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.springedumanager.web.dtos.UserDto;
import com.springedumanager.web.entities.User;
import com.springedumanager.web.repositories.UserRepository;

/**
 * Servicio utilizado para gestionar las operaciones
 * relacionadas con los usuarios dentro del sistema.
 * 
 * Esta clase implementa la interfaz {@code UserService}
 * y define la lógica necesaria para listar, registrar,
 * obtener y eliminar usuarios.
 * 
 * Utiliza el repositorio correspondiente para realizar
 * las operaciones de acceso a datos.
 * 
 * @author Valeria Oliva
 * @version 1.0
 */
@Service
public class UserServiceImpl implements UserService {
    /**
     * Componente encargado de realizar la encriptación
     * de las contraseñas de los usuarios mediante PasswordEncoder
     */
    private final PasswordEncoder passwordEncoder;
    /**
     * Repositorio encargado de gestionar las operaciones
     * de acceso a datos relacionado con los usuarios del sistema.
     */
    private final UserRepository repository;

    /**
     * Constructor que permite inicializar el servicio de usuarios
     * y la clase PasswordEncoder mediante la inyección de dependencias.
     * 
     * @param _repository     servicio utilizado para gestionar las operaciones
     *                        relacionadas con los usuarios.
     * @param passwordEncoder clase encargada de encriptar la contraseña
     */
    public UserServiceImpl(UserRepository _repository, PasswordEncoder passwordEncoder) {
        this.repository = _repository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Obtiene la lista de usuarios registrados.
     * 
     * Este método valida el valor del parámetro
     * de búsqueda. Si el valor es {@code null} o se encuentra vacío,
     * retorna la lista completa de usuarios. En caso contrario,
     * retorna la lista de usuarios que coinciden con el valor
     * entregado.
     * 
     * @param value parámetro opcional utilizado para filtrar
     *              los usuarios según su nombre.
     * @return lista de objetos {@code UserDto} que representan
     *         los usuarios encontrados obtenidos a través de la
     *         entidad {@code User}
     */
    @Override
    public List<UserDto> findUsers(String value) {
        List<User> users;

        if (value == null || value.isEmpty()) {
            users = this.repository.findAll();
        } else {
            users = this.repository.findByFirstNameContaining(value);
        }

        return users.stream()
                .map(user -> new UserDto(user.getId(), user.getFirstName(),
                        user.getLastName(), user.getEmail()))
                .collect(Collectors.toList());
    }

    /**
     * Registra o actualiza un usuario en el sistema.
     * 
     * Este método recibe el objeto {@code UserDto} con la información
     * del usuario. Si el identificador del usuario no es {@code null}
     * se asume que corresponde a una edición y se obtiene el usuario
     * existente desde el rrepositorio. En caso contrario, crea una
     * instancia de {@code User}.
     * 
     * Posteriormente, se asigna los datos provenientes del {@code UserDto}.
     * En el caso del rol, si no se proporciona un valor, se asigna por
     * defecto el rol "USER".
     * 
     * Si la contraseña es distinta de {@code null} y no viene en blanco,
     * esta se encripta utilizando {@code PasswordEncoder}. En caso contrario,
     * mantiene la contraseña existente.
     * 
     * Finalmente, la información del usuario es almacenada en la base de
     * datos mediante el repositorio correspondiente.
     * 
     * @param _user objeto {@code UserDto} que contiene la
     *             información del usuario a registrar o actualizar.
     * 
     */
    @Override
    public void saveUser(UserDto _user) {
        User user;

        if (_user.getId() != null) {
            user = this.repository.findById(_user.getId())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        } else {
            user = new User();
        }

        user.setFirstName(_user.getFirstName());
        user.setLastName(_user.getLastName());
        user.setEmail(_user.getEmail());
        user.setRole(_user.getRole() != null ? _user.getRole() : "USER");

        if (_user.getPassword() != null && !_user.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(_user.getPassword()));
        }

        this.repository.save(user);
    }

    /**
     * Obtiene un usuario a través de su identificador único.
     * 
     * Este método recibe el identificador del usuario y consulta
     * en el repositorio correspondiente si existe un registro asociado
     * en la base de datos. Si el usuario no se encuentra registrado,
     * retorna {@code null}. En caso contrario, crea y retorna un
     * objeto {@code UserDto} con los datos obtenidos.
     * 
     * @param id identificador único del usuario.
     * @return objeto {@code UserDto} que contiene la
     *         información del usuario o {@code null} si no existe.
     */
    @Override
    public UserDto getUserById(Long id) {
        User userFound = this.repository.findById(id).orElse(null);

        if (userFound == null)
            return null;

        return new UserDto(userFound.getId(), userFound.getFirstName(), userFound.getLastName(), userFound.getEmail());
    }

    /**
     * Elimina un usuario del sistema.
     * 
     * Este método recibe el identificador del usuario y,
     * utilizando el repositorio correspondiente, elimina
     * el registro asociado en la base de datos.
     * 
     * @param id identificador único del usuario a eliminar.
     */
    @Override
    public void deleteUser(Long id) {
        this.repository.deleteById(id);
    }

    /**
     * Obtiene un usuario a través del correo electrónico.
     * 
     * Este método recibe el correo electrónico del usuario y,
     * utilizando el repositorio correspondiente, obtiene
     * el registro asociado en la base de datos.
     * 
     * Posteriormente, si el usuario es encontrado, crea y retorna
     * un objeto {@code UserDto} con la información obtenida. En
     * caso contrario, se lanza una excepción.
     * 
     * @param email correo electrónico del usuario a obtener.
     * @return objeto {@code UserDto} que contiene la
     *         información del usuario encontrado.
     */
    @Override
    public UserDto findByEmail(String email) {
        User user = this.repository.findByEmail(email).orElseThrow();

        return new UserDto(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail());
    }

    /**
     * Verifica si el correo electrónico se encuentra registrado
     * en la base de datos.
     * 
     * Este método recibe el correo electrónico del usuario y,
     * utilizando el repositorio correspondiente, verifica si 
     * existe un registro asociado en la base de datos. 
     * 
     * Si el correo electrónico se encuentra registrado, retorna 
     * {@code true}. En caso contrario, retorna {@code false}.
     * 
     * @param email correo electrónico a verificar.
     * @return {@code true} si el correo electrónico está
     *         registrado en la base de datos,
     *         {@code false} en caso contrario.
     */
    @Override
    public boolean existsByEmail(String email) {
        return this.repository.existsByEmail(email);
    }

}
