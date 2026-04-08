package com.springedumanager.web.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.springedumanager.web.dtos.UserDto;
import com.springedumanager.web.entities.User;
import com.springedumanager.web.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository repository;

    public UserServiceImpl(UserRepository _repository, PasswordEncoder passwordEncoder) {
        this.repository = _repository;
        this.passwordEncoder = passwordEncoder;
    }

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

    @Override
    public void saveUser(UserDto _user) {
        User user = new User();

        if (_user.getId() != null) {
            user.setId(_user.getId());
        }

        user.setFirstName(_user.getFirstName());
        user.setLastName(_user.getLastName());
        user.setEmail(_user.getEmail());

        this.repository.save(user);
    }

    @Override
    public UserDto getUserById(Long id) {
        User userFound = this.repository.findById(id).orElse(null);

        if (userFound == null)
            return null;

        return new UserDto(userFound.getId(), userFound.getFirstName(), userFound.getLastName(), userFound.getEmail());
    }

    @Override
    public void deleteUser(Long id) {
        this.repository.deleteById(id);
    }

    @Override
    public void register(UserDto _user) {
        User user = new User();

        user.setFirstName(_user.getFirstName());
        user.setLastName(_user.getLastName());
        user.setEmail(_user.getEmail());
        user.setPassword(passwordEncoder.encode(_user.getPassword()));
        user.setRole("USER");

        this.repository.save(user);
    }

}
