package com.sam.book_management.controller;

import com.sam.book_management.dto.CategoryDTO;
import com.sam.book_management.entity.Category;
import com.sam.book_management.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.swing.text.html.parser.Entity;
import java.net.URI;
import java.util.List;

@RestController
public class CategoryController {

    private CategoryService service;
    @Autowired
    public CategoryController(CategoryService service){
        this.service=service;
    }

    @GetMapping("/api/v1/categories")
    public ResponseEntity<List<CategoryDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/api/v1/categories/{id}")
    public ResponseEntity<EntityModel<CategoryDTO>> findById(@PathVariable Long id){
        CategoryDTO categoryDTO = service.findById(id);

        EntityModel<CategoryDTO> entityModel = EntityModel.of(categoryDTO);
        WebMvcLinkBuilder link = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(this.getClass()).findAll());
        entityModel.add(link.withRel("All categories : "));

        return ResponseEntity.ok(entityModel);

    }

    @PostMapping("/api/v1/categories")
    public ResponseEntity<Category> save(@RequestBody @Valid Category category){
        Category savedCategory = service.save(category);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("{id}")
                .buildAndExpand(category.getId())
                .toUri();
        return ResponseEntity.created(uri).body(savedCategory);
    }

    @PutMapping("/api/v1/categories/{id}")
    public ResponseEntity<Category> update(@PathVariable Long id, @Valid @RequestBody Category category){
        Category updatedCategory = service.update(id,category);
        return ResponseEntity.ok(updatedCategory);
    }

    @DeleteMapping("/api/v1/categories/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
