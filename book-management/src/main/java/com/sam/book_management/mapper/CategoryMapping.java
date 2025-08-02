package com.sam.book_management.mapper;

import com.sam.book_management.dto.CategoryDTO;
import com.sam.book_management.entity.Book;
import com.sam.book_management.entity.Category;

import java.util.List;

public class CategoryMapping {
    public static CategoryDTO toCategoryDTO(Category category) {
        return new CategoryDTO(category.getId(), category.getName(),
                category.getBooks().stream().map(Book::getTitle).toList());
    }

    public static List<CategoryDTO> toCategoryDTOList(List<Category> categories) {
        return categories.stream()
                .map(CategoryMapping::toCategoryDTO)
                .toList();
    }
}
