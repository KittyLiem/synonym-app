package org.asa.kitty.synonymapp.service;

import java.util.Optional;

import org.asa.kitty.synonymapp.model.SynonymEntity;
import org.asa.kitty.synonymapp.repository.SynonymRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SynonymService {
    private final SynonymRepository repository;

    public SynonymService(SynonymRepository repository) {
        this.repository = repository;
    }

    public SynonymEntity save(SynonymEntity user) {
        return repository.save(user);
    }

    public SynonymEntity findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Synonym not found"));
    }
}
