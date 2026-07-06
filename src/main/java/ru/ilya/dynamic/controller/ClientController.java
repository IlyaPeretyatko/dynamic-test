package ru.ilya.dynamic.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.ilya.dynamic.model.Client;
import ru.ilya.dynamic.service.ClientService;


@Controller
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("clients", service.findAll());
        return "clients/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("client", new Client());
        return "clients/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("client", service.findById(id));
        return "clients/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Client client) {
        service.save(client);
        return "redirect:/clients";
    }
}
