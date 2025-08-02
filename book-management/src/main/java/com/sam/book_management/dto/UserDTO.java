package com.sam.book_management.dto;
import java.util.List;
public class UserDTO {
    private Long id;
    private String name;
    private String role;
    private List<String> borrowedBookTitles;

    public UserDTO(Long id, String name, String role, List<String> borrowedBookTitles) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.borrowedBookTitles = borrowedBookTitles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<String> getBorrowedBookTitles() {
        return borrowedBookTitles;
    }

    public void setBorrowedBookTitles(List<String> borrowedBookTitles) {
        this.borrowedBookTitles = borrowedBookTitles;
    }

    @Override
    public String toString() {
        return "UserDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", role='" + role + '\'' +
                ", borrowedBookTitles=" + borrowedBookTitles +
                '}';
    }
}
