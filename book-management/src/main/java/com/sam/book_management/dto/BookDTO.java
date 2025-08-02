package com.sam.book_management.dto;

import java.util.Date;
import java.util.List;

public class BookDTO {
    private Long id;
    private String title;
    private String isbn;
    private Double price;
    private Date publishDate;
    private String authorName;
    private List<String> categoryNames;

    public BookDTO(Long id, String title, String isbn, Double price, Date publishDate, String authorName, List<String> categoryNames) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.price = price;
        this.publishDate = publishDate;
        this.authorName = authorName;
        this.categoryNames = categoryNames;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Date getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(Date publishDate) {
        this.publishDate = publishDate;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public List<String> getCategoryNames() {
        return categoryNames;
    }

    public void setCategoryNames(List<String> categoryNames) {
        this.categoryNames = categoryNames;
    }

    @Override
    public String toString() {
        return "BookDTO{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", isbn='" + isbn + '\'' +
                ", price=" + price +
                ", publishDate=" + publishDate +
                ", authorName='" + authorName + '\'' +
                ", categoryNames=" + categoryNames +
                '}';
    }
}
