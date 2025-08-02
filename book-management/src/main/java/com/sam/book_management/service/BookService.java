package com.sam.book_management.service;


import com.sam.book_management.dto.BookDTO;
import com.sam.book_management.entity.Book;
import com.sam.book_management.entity.Category;
import com.sam.book_management.exception.BookNotFoundException;
import com.sam.book_management.exception.CategoryNotFoundException;
import com.sam.book_management.mapper.BookMapping;
import com.sam.book_management.repository.BookRepository;
import com.sam.book_management.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    private BookRepository repository;
    private CategoryRepository categoryRepository;

    @Autowired
    public BookService(BookRepository repository, CategoryRepository categoryRepository) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
    }

    public List<BookDTO> findAll(){
        return BookMapping.toBookDTOList(repository.findAll());
    }

    public BookDTO findById(Long id){
        Book book =  repository.findById(id).orElseThrow(()->new BookNotFoundException("Book doesn't exist with given id : "+id));
        return BookMapping.toBookDTO(book);
    }

    public Book save(Book book){
        List<Category> managedCategories = new ArrayList<>();
        for (Category category : book.getCategories()) {
            if (category.getId() != null) {
                Category existingCategory = categoryRepository.findById(category.getId())
                        .orElseThrow(()->new CategoryNotFoundException("Category doesn't exists with id :"+category.getId()));
                managedCategories.add(existingCategory);
            } else {

                categoryRepository.save(category); //  I need to save it explicitly to avoid detached entity error(what to do if I don't want this logic
                managedCategories.add(category);   // because I need to add extra dependency to book service and I want to avoid that
            }
        }
        book.setCategories(managedCategories);
        return repository.save(book);
    }

    public Book update(Long id , Book book){
        Book savedBook = repository.findById(id).orElseThrow(()->new BookNotFoundException("Book doesn't exist with given id : "+id));

        savedBook.setAuthor(book.getAuthor());
        savedBook.setCategories(book.getCategories());
        savedBook.setIsbn(book.getIsbn());
        savedBook.setPrice(book.getPrice());
        savedBook.setTitle(book.getTitle());
        savedBook.setPublishDate(book.getPublishDate());

        return repository.save(savedBook);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

}
