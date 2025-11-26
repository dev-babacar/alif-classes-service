package net.atos.alif.repository;

import net.atos.alif.entities.CompetencePersonneEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompetencePersonneRepository extends JpaRepository<CompetencePersonneEntity, Long> {
}
