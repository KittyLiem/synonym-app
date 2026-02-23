package org.asa.kitty.synonymapp.controllers;

import org.asa.kitty.synonymapp.model.SynonymEntity;
import org.asa.kitty.synonymapp.repository.SynonymRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(path = "/synonyms")
public class MainController {

    @Autowired
    private SynonymRepository synonymRepository;

//    @PostMapping(path = "/")
//    public @ResponseBody String addNewSynonym() {
//        SynonymEntity synonym = new SynonymEntity();
//        synonym.setWord("test");
//        synonym.setSynonyms(Arrays.stream(new String[]{"test1", "test2"}).toList());
//        synonymRepository.save(synonym);
//        return "OK";
//    }

    @GetMapping(path = "/")
    public @ResponseBody Iterable<SynonymEntity> getAllSynonym() {
        return synonymRepository.findAll();
    }

}
