package org.asa.kitty.synonymapp.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
@Table(name = "synonyms")
public class SynonymEntity {

    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    @Column(nullable = false)
    private String word;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "synonym_values",
            joinColumns = @JoinColumn(name = "synonym_id")
    )
    @Column(name = "value", nullable = false)
    private List<String> synonyms;

    protected SynonymEntity() {
        // required by JPA
    }

    public void setSynonyms(final List<String> synonyms) {
        this.synonyms = (synonyms == null) ? new ArrayList<>() : new ArrayList<>(synonyms);
    }

}
