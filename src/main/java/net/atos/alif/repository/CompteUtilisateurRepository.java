package net.atos.alif.repository;

import net.atos.alif.entities.CompteUtilisateurEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteUtilisateurRepository extends JpaRepository<CompteUtilisateurEntity, Long> {
}
