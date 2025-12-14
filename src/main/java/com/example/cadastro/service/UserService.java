package com.example.cadastro.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cadastro.model.User;
import com.example.cadastro.repository.UserRepository;

@Service
public class UserService {

  @Autowired
  private UserRepository repository;

  public List<User> findAll() {
    return repository.findAll();
  }

  public Optional<User> findById(Long id) {
    return repository.findById(id);
  }

  public void deleteUserById(Long id) {
    repository.deleteById(id);
  }

  public User saveUser(User user) {
    return repository.save(user);
  }

}
