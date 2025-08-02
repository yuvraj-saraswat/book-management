package com.sam.book_management.service;

import com.sam.book_management.dto.AuthorDTO;
import com.sam.book_management.entity.Author;
import com.sam.book_management.entity.Book;
import com.sam.book_management.exception.AuthorNotFoundException;
import com.sam.book_management.mapper.AuthorMapping;
import com.sam.book_management.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    private AuthorRepository repository;

    @Autowired
    public AuthorService(AuthorRepository repository){
        this.repository = repository;
    }

    public List<AuthorDTO> findAll(){
        return AuthorMapping.toAuthorDTOList(repository.findAll());
    }

    public AuthorDTO findById(Long id){
        Author author = repository.findById(id).orElseThrow(()->new AuthorNotFoundException("Author doesn't exist with id : "+id));
        return AuthorMapping.toAuthorDTO(author);
    }

    public Author save (Author author){
        // I am adding if because in book entity author field is set to nullable = false and while posting it creates issue
        if(author.getBooks()!=null){
            for(Book book: author.getBooks()) book.setAuthor(author);
        }
        return repository.save(author);
    }

    public Author update(Long id, Author author){
        Author updatedAuthor = repository.findById(id).orElseThrow(()->new AuthorNotFoundException("Author doesn't exist with id : "+ id));

        updatedAuthor.setBooks(author.getBooks());
        updatedAuthor.setEmail(author.getEmail());
        updatedAuthor.setName(author.getName());

        return repository.save(updatedAuthor);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}
