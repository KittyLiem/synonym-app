package org.asa.kitty.synonymapp.repository;


import org.asa.kitty.synonymapp.model.SynonymEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SynonymRepository extends JpaRepository<SynonymEntity, Long> {
}
