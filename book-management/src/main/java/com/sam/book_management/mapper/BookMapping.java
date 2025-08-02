package com.sam.book_management.mapper;

import com.sam.book_management.dto.BookDTO;
import com.sam.book_management.entity.Book;
import com.sam.book_management.entity.Category;
import java.util.List;

public class BookMapping {
    public static BookDTO toBookDTO(Book book) {
        return new BookDTO(book.getId(), book.getTitle(), book.getIsbn(), book.getPrice()
                , book.getPublishDate(), book.getAuthor().getName()
                , book.getCategories().stream().map(Category::getName).toList());
    }

    public static List<BookDTO> toBookDTOList(List<Book> books){
        return books.stream()
                .map(BookMapping::toBookDTO)
                .toList();
    }

}
