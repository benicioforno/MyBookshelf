package com.example.MyBookshelf.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.MyBookshelf.Model.Category;
import com.example.MyBookshelf.Repository.CategoryRepository;

@Controller
@RequestMapping("/categories")
public class CategoryController {
    
    @Autowired
    CategoryRepository categoryRepository;

    @GetMapping
    public String list(Model model){
        model.addAttribute("category", categoryRepository.findAll());
        return "view/listCategory";
    }

    @GetMapping("/new")
    public String newCategory(Model model){
        model.addAttribute("category", new Category());
        return "view/formCategory";
    }

    @PostMapping
    public String save(@ModelAttribute Category category){
        categoryRepository.save(category);
        return "redirect:/categories";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model){
        Category category = categoryRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid category: " + id));
        model.addAttribute("category", category);
        return "view/formCategory";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        categoryRepository.deleteById(id);
        return "redirect:/categories";
    }
}
