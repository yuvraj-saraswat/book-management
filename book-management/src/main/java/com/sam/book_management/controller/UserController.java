package com.sam.book_management.controller;

import com.sam.book_management.dto.UserDTO;
import com.sam.book_management.entity.User;
import com.sam.book_management.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class UserController {
    private UserService service;

    @Autowired
    public UserController(UserService service){
        this.service=service;
    }

    @GetMapping(path = "/api/v1/users")
    public ResponseEntity<List<UserDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping(path = "/api/v1/users/{id}")
    public ResponseEntity<EntityModel<UserDTO>> findById(@PathVariable Long id){
        UserDTO userDTO = service.findById(id);

        EntityModel<UserDTO> model = EntityModel.of(userDTO);
        WebMvcLinkBuilder link = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(this.getClass()).findAll());
        model.add(link.withRel("All user "));

        return ResponseEntity.ok(model);
    }

    @PostMapping("/api/v1/users")
    public ResponseEntity<User> save(@RequestBody User user){
        User savedUser = service.save(user);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("{id}")
                .buildAndExpand(user.getId())
                .toUri();

        return ResponseEntity.created(uri).body(savedUser);
    }

    @PutMapping("/api/v1/users/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @Valid @RequestBody User user){
        User updatedUser = service.update(id,user);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/api/v1/users")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
