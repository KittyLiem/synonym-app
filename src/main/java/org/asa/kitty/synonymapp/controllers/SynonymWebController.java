package org.asa.kitty.synonymapp.controllers;

import java.util.List;

import org.asa.kitty.synonymapp.service.SynonymService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/synonyms")
public class SynonymWebController {

    private final SynonymService service;

    public SynonymWebController(SynonymService service) {
        this.service = service;
    }

    @GetMapping
    public String showPage(Model model) {
        model.addAttribute("synonyms", service.getAllSynonyms());
        return "synonyms";
    }

    @PostMapping
    public String create(@RequestParam String word,
                         @RequestParam List<String> synonyms) {
        service.create(word, synonyms);
        return "redirect:/admin/synonyms";
    }
}
