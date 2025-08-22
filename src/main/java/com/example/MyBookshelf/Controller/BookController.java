package com.example.MyBookshelf.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.MyBookshelf.Model.Author;
import com.example.MyBookshelf.Model.Book;
import com.example.MyBookshelf.Model.Category;
import com.example.MyBookshelf.Repository.AuthorRepository;
import com.example.MyBookshelf.Repository.BookRepository;
import com.example.MyBookshelf.Repository.CategoryRepository;

@Controller
@RequestMapping("/books")
public class BookController {
    
    @Autowired
    BookRepository bookRepository;

    @Autowired
    AuthorRepository authorRepository;

    @Autowired
    CategoryRepository categoryRepository;
    
    @GetMapping
    public String list(Model model, @RequestParam(required = false) Long authorId, @RequestParam(required = false) Long categoryId) {

        List<Book> books;

        if(authorId != null){
            Author author = authorRepository.findById(authorId).orElse(null);
            books = bookRepository.findByAuthor(author);
        } else if(categoryId != null){
            Category category = categoryRepository.findById(categoryId).orElse(null);
            books = bookRepository.findByCategory(category);
        } else {
            books = bookRepository.findAll();
        }

        model.addAttribute("books", books); // Corrected attribute name
        model.addAttribute("allAuthors", authorRepository.findAll());
        model.addAttribute("allCategories", categoryRepository.findAll());
        return "view/listBook";
    }

    @GetMapping("/new")
    public String newBook(Model model){
        List<Author> authors = authorRepository.findAll();

        List<Category> categories = categoryRepository.findAll();
        
        model.addAttribute("book", new Book());
        model.addAttribute("allAuthors", authors);
        model.addAttribute("allCategories", categories);
        return "view/formBook";
    }

    @PostMapping
    public String save(@ModelAttribute Book book){
        bookRepository.save(book);
        return "redirect:/books";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model){
        Book book = bookRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid book: " + id));

        List<Author> authors = authorRepository.findAll();

        List<Category> categories = categoryRepository.findAll();

        model.addAttribute("book", book);
        model.addAttribute("allAuthors", authors);
        model.addAttribute("allCategories", categories);
        return "view/formBook";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        bookRepository.deleteById(id);
        return "redirect:/books";
    }
}
