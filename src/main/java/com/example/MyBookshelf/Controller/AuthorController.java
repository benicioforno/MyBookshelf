package com.example.MyBookshelf.Controller;

import com.example.MyBookshelf.Model.Author;
import com.example.MyBookshelf.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    AuthorRepository repository;

    @GetMapping
    public String list(Model model){
        model.addAttribute("authors", repository.findAll());
        return "view/listAuthor";
    }

    @GetMapping("/new")
    public String newAuthor(Model model){
        model.addAttribute("author", new Author());
        return "view/formAuthor";
    }

    @PostMapping
    public String save(@ModelAttribute Author author){
        repository.save(author);
        return "redirect:/authors";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model){
        Author author = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid author: " + id));
        model.addAttribute("author", author);
        return "view/formAuthor";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        repository.deleteById(id);
        return "redirect:/authors";
    }
}
