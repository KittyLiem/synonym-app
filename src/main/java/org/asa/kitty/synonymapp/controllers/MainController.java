package org.asa.kitty.synonymapp.controllers;

import java.util.Arrays;

import org.asa.kitty.synonymapp.model.SynonymEntity;
import org.asa.kitty.synonymapp.openapi.synonyms.api.model.Synonym;
import org.asa.kitty.synonymapp.repository.SynonymRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@Controller
@RequestMapping(path = "/synonyms")
public class MainController {

    @Autowired
    private SynonymRepository synonymRepository;

    @PostMapping(path = "synonyms/add")
    public @ResponseBody String addNewSynonym() {
        SynonymEntity synonym = new SynonymEntity();
        synonym.setWord("test");
        synonym.setSynonyms(Arrays.stream(new String[]{"test1", "test2"}).toList());
        synonymRepository.save(synonym);
        return "OK";
    }

    @PostMapping("/admin/synonyms")
    @ResponseStatus(HttpStatus.CREATED)
    public SynonymEntity create(@RequestBody SynonymEntity synonymEntity) {
        return synonymRepository.save(synonymEntity);
    }

    @GetMapping(path = "/synonyms")
    public @ResponseBody Iterable<SynonymEntity> getAllSynonym() {
        return synonymRepository.findAll();
    }

}
