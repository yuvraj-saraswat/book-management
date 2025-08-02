package com.sam.book_management.mapper;

import com.sam.book_management.dto.UserDTO;
import com.sam.book_management.entity.Book;
import com.sam.book_management.entity.User;
import com.sam.book_management.exception.CustomizedResponseEntityHandler;

import java.util.List;

public class UserMapping {
    public static UserDTO toUserDTO(User user) {
        return new UserDTO(user.getId(), user.getName(), user.getRole(),
                user.getBorrowedBooks().stream()
                        .map(Book::getTitle).toList());
    }

    public static List<UserDTO> toUserDTOList(List<User> users) {
        return users.stream()
                .map(UserMapping::toUserDTO)
                .toList();
    }
}
