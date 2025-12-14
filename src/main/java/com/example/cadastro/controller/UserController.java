package com.example.cadastro.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cadastro.model.User;
import com.example.cadastro.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

  @Autowired
  private UserService service;

  // @PutMapping
  // public ResponseEntity<User> updateUser(User user) {
  //   return ResponseEntity.ok().body(service.saveUser(user));
  // }
  @PostMapping
  public ResponseEntity<User> saveNewUser(@RequestBody User user) {
    return ResponseEntity.ok().body(service.saveUser(user));
  }

  @GetMapping
  public ResponseEntity<List<User>> findAllUsers() {
    return ResponseEntity.ok().body(service.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Optional<User>> findUserById(@PathVariable("id") Long id) {
    Optional<User> userIfExists = service.findById(id);
    if (userIfExists.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok().body(service.findById(id));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteUserById(@PathVariable("id") Long id) {
    Optional<User> userIfExists = service.findById(id);
    if (userIfExists.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    service.deleteUserById(id);
    return ResponseEntity.noContent().build();
  }

}
