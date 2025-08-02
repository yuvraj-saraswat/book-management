package com.sam.book_management.service;

import com.sam.book_management.dto.CategoryDTO;
import com.sam.book_management.entity.Book;
import com.sam.book_management.entity.Category;
import com.sam.book_management.exception.BookNotFoundException;
import com.sam.book_management.exception.CategoryNotFoundException;
import com.sam.book_management.mapper.CategoryMapping;
import com.sam.book_management.repository.BookRepository;
import com.sam.book_management.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    private CategoryRepository repository;
    private BookRepository bookRepository;

    @Autowired
    public CategoryService(CategoryRepository repository, BookRepository bookRepository){
        this.repository = repository;
        this.bookRepository = bookRepository;
    }

    public List<CategoryDTO> findAll(){
        return CategoryMapping.toCategoryDTOList(repository.findAll());
    }

    public CategoryDTO findById(Long id){
        Category category  = repository.findById(id).orElseThrow(()->new CategoryNotFoundException("Category doesn't exists with id :"+id));
        return CategoryMapping.toCategoryDTO(category);
    }

    public Category save(Category category){
        List<Book> managedBooks = new ArrayList<>();

        for(Book book : category.getBooks()){
            if(book.getId()!=null){
                Book savedBook = bookRepository.findById(book.getId()).orElseThrow(()-> new BookNotFoundException("Book Doesn't exists with id "+category.getId()));
                managedBooks.add(savedBook);
            }
            else{
                bookRepository.save(book);
                managedBooks.add(book);
            }
        }
        category.setBooks(managedBooks);
        return repository.save(category);
    }

    public Category update(Long id, Category category){
        Category updatedCategory = repository.findById(id).orElseThrow(()->new CategoryNotFoundException("Category doesn't exist with given id "+id));

        updatedCategory.setBooks(category.getBooks());
        updatedCategory.setName(category.getName());

        return repository.save(updatedCategory);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}
