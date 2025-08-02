package com.sam.book_management.service;

import com.sam.book_management.dto.UserDTO;
import com.sam.book_management.entity.User;
import com.sam.book_management.exception.UserNotFoundException;
import com.sam.book_management.mapper.UserMapping;
import com.sam.book_management.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private UserRepository repository;

    public UserService(UserRepository repository){
        this.repository = repository;
    }

    public List<UserDTO> findAll(){
        return UserMapping.toUserDTOList(repository.findAll());
    }

    public UserDTO findById(Long id){
        User user = repository.findById(id).orElseThrow(()->new UserNotFoundException("User doesn't exist with id :"+id));
        return UserMapping.toUserDTO(user);
    }

    public User save(User user){
        return repository.save(user);
    }

    public User update(Long id, User user){
        User updatedUser = repository.findById(id).orElseThrow(()->new UserNotFoundException("User doesn't exist with id :"+id));

        updatedUser.setBorrowedBooks(user.getBorrowedBooks());
        updatedUser.setEmail(user.getEmail());
        updatedUser.setRole(user.getRole());
        updatedUser.setName(user.getName());

        return repository.save(updatedUser);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}
