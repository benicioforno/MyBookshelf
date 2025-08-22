package com.example.MyBookshelf.Repository;

import com.example.MyBookshelf.Model.Author;
import com.example.MyBookshelf.Model.Book;
import com.example.MyBookshelf.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long>  {

    List<Book> findByAuthor(Author author);

    List<Book> findByCategory(Category category);

}
