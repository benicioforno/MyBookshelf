package com.example.MyBookshelf.Repository;

import com.example.MyBookshelf.Model.Author;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {

}
