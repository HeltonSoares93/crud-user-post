package com.example.cadastro.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cadastro.model.Post;
import com.example.cadastro.repository.PostRepository;

@Service
public class PostService {

  @Autowired
  private PostRepository repository;

  public List<Post> listUserPosts(String name) {
    return repository.findByUser_Name(name);
  }

  public List<Post> findAll() {
    return repository.findAll();
  }

  public Optional<Post> findById(Long id) {
    return repository.findById(id);
  }

  public Post savePost(Post newPost) {
    return repository.save(newPost);
  }

  public void deletePost(Long id) {
    repository.deleteById(id);
  }

}
