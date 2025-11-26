package net.atos.alif.repository;

import net.atos.alif.entities.StagiaireEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StagiaireRepository extends JpaRepository<StagiaireEntity, Long> {
}
