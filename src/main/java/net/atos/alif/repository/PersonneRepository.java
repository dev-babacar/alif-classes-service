package net.atos.alif.repository;

import net.atos.alif.entities.PersonneEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface PersonneRepository extends JpaRepository<PersonneEntity, Long> {

    // Start user code
    List<PersonneEntity> findPersonneByNomAndPrenom(String nom, String prenom);

    List<PersonneEntity> findPersonneByNomOrPrenom(String nom, String prenom);
    List<PersonneEntity> findPersonneByNomIgnoreCase(String nom);
    List<PersonneEntity> findPersonneByPrenomIgnoreCase(String prenom);
    List<PersonneEntity> findPersonneByDateNaissance(Date dateNaissance);

    // end user code
}
