package com.springedumanager.web.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.springedumanager.web.dtos.UserDto;
import com.springedumanager.web.entities.User;
import com.springedumanager.web.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository repository;

    public UserServiceImpl(UserRepository _repository) {
        this.repository = _repository;
    }

    @Override
    public List<UserDto> findUsers(){
        List<User> users;
        users = this.repository.findAll();

        return users.stream()
                .map(user -> new UserDto(user.getId(), user.getFirstName(),
                        user.getLastName(), user.getEmail()))
                .collect(Collectors.toList());
    }
}
