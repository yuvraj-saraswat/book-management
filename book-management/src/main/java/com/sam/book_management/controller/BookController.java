package com.sam.book_management.controller;

import com.sam.book_management.dto.BookDTO;
import com.sam.book_management.entity.Book;
import com.sam.book_management.service.BookService;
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
public class BookController {

    private BookService service;

    @Autowired
    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping(path="/api/v1/books")
    public ResponseEntity<List<BookDTO>> findAll(){
//        List<BookDTO> books = service.findAll();
//        return new ResponseEntity<>(books, HttpStatus.OK);
        // status code 200 (whenever we are f
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping(path="/api/v1/books/{id}")
    public ResponseEntity<EntityModel<BookDTO>> findById(@PathVariable Long id ){
        BookDTO bookDTO = service.findById(id);

        EntityModel<BookDTO> model = EntityModel.of(bookDTO);
        WebMvcLinkBuilder link = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(this.getClass()).findAll());
        model.add(link.withRel("all-books"));

        return ResponseEntity.ok(model);
    }


    @PostMapping(path = "/api/v1/books")
    public ResponseEntity<Book> save(@RequestBody @Valid Book book){

        Book savedBook = service.save(book);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedBook.getId())
                .toUri();

        return ResponseEntity.created(location).body(savedBook);
    }

    @PutMapping(path = "/api/v1/books/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody @Valid Book book){
        Book updatedBook = service.update(id,book);
        return ResponseEntity.ok(updatedBook);

    }

    @DeleteMapping(path = "/api/v1/books/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }




}
