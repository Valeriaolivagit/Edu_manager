package com.springedumanager.web.services;

import java.util.List;

import com.springedumanager.web.dtos.UserDto;

public interface UserService {
      public List<UserDto> findUsers(String value);

      void saveUser(UserDto user);

      UserDto getUserById(Long id);

      void deleteUser(Long id);

      void register(UserDto user);
}
