package org.asa.kitty.synonymapp.service;

import java.util.List;
import java.util.Optional;

import org.asa.kitty.synonymapp.model.SynonymEntity;
import org.asa.kitty.synonymapp.repository.SynonymRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SynonymService {

    private final SynonymRepository repository;

    public SynonymService(SynonymRepository repository) {
        this.repository = repository;
    }


    public SynonymEntity findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Synonym not found"));
    }

    public SynonymEntity create(SynonymEntity entity) {
        return repository.save(entity);
    }

    public SynonymEntity create(String word, List<String> synonyms) {
        SynonymEntity entity = new SynonymEntity();
        entity.setWord(word);
        entity.setSynonyms(synonyms);
        return repository.save(entity);
    }



    @Transactional(readOnly = true)
    public SynonymEntity get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Transactional(readOnly = true)
    public Iterable<SynonymEntity> getAllSynonyms() {
        return repository.findAll();
    }

    public SynonymEntity update(Long id, String word) {
        SynonymEntity existing = get(id);
        existing.setWord(word);
        return repository.save(existing);
    }

    public void delete(Long id) {
        SynonymEntity existing = get(id);
        repository.delete(existing);
    }
}
