package ru.ilya.dynamic.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.ilya.dynamic.dto.ReadingForm;
import ru.ilya.dynamic.service.BookService;
import ru.ilya.dynamic.service.ClientService;
import ru.ilya.dynamic.service.ReadingService;


@Controller
@RequestMapping("/readings")
@RequiredArgsConstructor
public class ReadingController {
    private final ReadingService readingService;
    private final ClientService clientService;
    private final BookService bookService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("readings", readingService.getAllReadings());
        return "readings/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("readingForm", new ReadingForm());
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("books", bookService.findAll());
        return "readings/form";
    }

    @PostMapping
    public String create(@ModelAttribute ReadingForm readingForm) {
        readingService.create(readingForm.getClientId(), readingForm.getBookId());
        return "redirect:/readings";
    }

}
