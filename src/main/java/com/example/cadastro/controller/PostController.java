package com.example.cadastro.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.cadastro.model.Post;
import com.example.cadastro.service.PostService;

@RestController
@RequestMapping("/posts")
public class PostController {

  @Autowired
  private PostService service;

  @GetMapping
  public ResponseEntity<List<Post>> findAllPosts() {
    return ResponseEntity.ok().body(service.findAll());
  }

  @GetMapping("user")
  public ResponseEntity<List<Post>> findByUserName(@RequestParam("user") String userName) {
    return ResponseEntity.ok().body(service.listUserPosts(userName));
  }

  @PostMapping
  public ResponseEntity<Post> saveNewPost(@RequestBody Post post) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.savePost(post));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Post> updatePost(@PathVariable("id") Long id, @RequestBody Post post) {
    Optional<Post> postIfExistis = service.findById(id);
    if (postIfExistis.isEmpty()) {
      return ResponseEntity.notFound().build();
    }
    post.setId(id);
    return ResponseEntity.ok().body(service.savePost(post));
  }

}
