package com.sam.book_management.mapper;

import com.sam.book_management.dto.AuthorDTO;
import com.sam.book_management.entity.Author;
import com.sam.book_management.entity.Book;

import java.util.List;

public class AuthorMapping {

    public static AuthorDTO toAuthorDTO(Author author) {
        return new AuthorDTO(author.getId(), author.getName()
                , author.getBooks().stream().map(Book::getTitle).toList());
    }

    public static List<AuthorDTO> toAuthorDTOList(List<Author> authors) {
        return authors.stream()
                .map(AuthorMapping::toAuthorDTO)
                .toList();
    }
}
