package org.asa.kitty.synonymapp.repository;


import org.asa.kitty.synonymapp.model.SynonymEntity;
import org.springframework.data.repository.CrudRepository;

public interface SynonymRepository extends CrudRepository<SynonymEntity, Long> {

}
