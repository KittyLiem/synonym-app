package org.asa.kitty.synonymapp.delegate;

import java.util.List;

import org.asa.kitty.openapi.api.SynonymsApiDelegate;
import org.asa.kitty.openapi.model.Synonym;
import org.asa.kitty.openapi.model.SynonymRequest;
import org.springframework.http.ResponseEntity;

public class SynonymDelegate implements SynonymsApiDelegate {

    @Override
    public ResponseEntity<Synonym> createSynonym(SynonymRequest synonymRequest) {
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<Void> deleteSynonym(Long id) {
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<List<Synonym>>  getAllSynonyms() {
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<Synonym> updateSynonym(Long id) {
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<List<Synonym>> getSynonym(Long id) {
        return ResponseEntity.ok().build();
    }
}
