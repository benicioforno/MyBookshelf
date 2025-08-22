package com.example.MyBookshelf.Model;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;

    private String title;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    private LocalDate startToRead;
    private LocalDate endToRead;
    private Boolean isFinished;

    public Book(){}

    public Book(String title, Category category, Author author, Boolean isFinished, LocalDate startToRead, LocalDate endToRead) {
        setTitle(title);
        setCategory(category);
        setAuthor(author);
        setIsFinished(isFinished);
        setStartToRead(startToRead);
        setEndToRead(endToRead);
    }

    public void setIsFinished(Boolean isFinished){
        this.isFinished = isFinished;
    }

    public Boolean getIsFinished(){
        return this.isFinished;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return this.id;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setStartToRead(LocalDate startToRead) {
        this.startToRead = startToRead;
    }

     public void setEndToRead(LocalDate endToRead) {
        this.endToRead = endToRead;
    }

    public String getTitle() {
        return title;
    }

    public Category getCategory() {
        return this.category;
    }

    public LocalDate getStartToRead() {
        return this.startToRead;
    }

    public LocalDate getEndToRead() {
        return this.endToRead;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(getTitle(), book.getTitle()) && Objects.equals(getCategory(), book.getCategory()) && Objects.equals(getStartToRead(), book.getStartToRead());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTitle(), getCategory(), getStartToRead());
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", start to read=" + startToRead +
                '}';
    }
}
