package ru.ilya.dynamic.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.ilya.dynamic.model.Book;
import ru.ilya.dynamic.service.BookService;

@Controller
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", service.findAll());
        return "books/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", service.findById(id));
        return "books/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("book") Book book, BindingResult bindingResult) {
        if (service.isbnExists(book)) {
            bindingResult.rejectValue("isbn", "duplicate", "Книга с таким ISBN уже существует");
            return "books/form";
        }
        service.save(book);
        return "redirect:/books";
    }
}
