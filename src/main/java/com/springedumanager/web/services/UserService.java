package com.springedumanager.web.services;

import java.util.List;

import com.springedumanager.web.dtos.UserDto;

public interface UserService {
      public List<UserDto> findUsers();
}
