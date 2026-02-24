package org.asa.kitty.synonymapp.apiimpl;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.asa.kitty.synonymapp.model.SynonymEntity;
import org.asa.kitty.synonymapp.openapi.synonyms.api.SynonymsApiDelegate;
import org.asa.kitty.synonymapp.openapi.synonyms.api.model.Synonym;
import org.asa.kitty.synonymapp.openapi.synonyms.api.model.SynonymRequest;
import org.asa.kitty.synonymapp.service.SynonymService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class SynonymsApiDelegateImpl implements SynonymsApiDelegate {

    private final SynonymService synonymService;

    public SynonymsApiDelegateImpl(SynonymService synonymService) {
        this.synonymService = synonymService;
    }

    @Override
    public ResponseEntity<Synonym> createSynonym(SynonymRequest synonymRequest) {
        SynonymEntity entity = new SynonymEntity();
        entity.setWord(synonymRequest.getWord());
        entity.setSynonyms(synonymRequest.getSynonyms());

        SynonymEntity saved = synonymService.create(entity);

        Synonym response = new Synonym()
                .id(saved.getId())
                .word(saved.getWord())
                .synonyms(saved.getSynonyms());

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<List<Synonym>> getAllSynonyms() {

        List<Synonym> users = StreamSupport
                .stream(synonymService.getAllSynonyms().spliterator(), false)
                .map(this::mapToDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(users);
    }

    private Synonym mapToDto(SynonymEntity entity) {
        return new Synonym()
                .id(entity.getId())
                .word(entity.getWord())
                .synonyms(entity.getSynonyms());
    }
}
