package com.springedumanager.web.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springedumanager.web.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
      List<User> findByFirstNameContaining(String value);

      Optional<User> findByEmail (String email);

}
