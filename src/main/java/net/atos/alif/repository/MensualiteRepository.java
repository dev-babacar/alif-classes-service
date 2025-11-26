package net.atos.alif.repository;

import net.atos.alif.entities.MensualiteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MensualiteRepository extends JpaRepository<MensualiteEntity, Long> {
}
