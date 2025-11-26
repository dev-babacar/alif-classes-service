package net.atos.alif.repository;

import net.atos.alif.entities.NiveauEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NiveauRepository extends JpaRepository<NiveauEntity, Long> {
}
