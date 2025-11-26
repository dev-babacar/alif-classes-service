package net.atos.alif.repository;

import net.atos.alif.entities.EvaluateurEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EvaluateurRepository extends JpaRepository<EvaluateurEntity, Long> {
}
