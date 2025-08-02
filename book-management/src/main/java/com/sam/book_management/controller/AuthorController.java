package com.sam.book_management.controller;

import com.sam.book_management.dto.AuthorDTO;
import com.sam.book_management.entity.Author;
import com.sam.book_management.service.AuthorService;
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
public class AuthorController {
    private AuthorService service;

    @Autowired
    public AuthorController(AuthorService service){
        this.service=service;
    }

    @GetMapping(path = "api/v1/authors")
    public ResponseEntity<List<AuthorDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping(path = "api/v1/authors/{id}")
    public ResponseEntity<EntityModel<AuthorDTO>> findById(@PathVariable Long id){
        AuthorDTO authorDTO = service.findById(id);

        EntityModel<AuthorDTO> entityModel = EntityModel.of(authorDTO);
        WebMvcLinkBuilder link = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(this.getClass()).findAll());
        entityModel.add(link.withRel("All authors "));

        return ResponseEntity.ok(entityModel);
    }

    @PostMapping(path = "api/v1/authors")
    public ResponseEntity<Author> save(@RequestBody @Valid Author author){
        Author savedAuthor = service.save(author);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("{id}")
                .buildAndExpand(savedAuthor.getId())
                .toUri();

        return ResponseEntity.created(location).body(savedAuthor);

    }

    @PutMapping(path = "api/v1/authors/{id}")
    public ResponseEntity<Author> update(@PathVariable Long id , @RequestBody @Valid Author author){
        Author updatedAuthor = service.update(id,author);
        return ResponseEntity.ok(updatedAuthor);
    }

    @DeleteMapping(path = "api/v1/authors/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
