package net.atos.alif.repository;

import net.atos.alif.entities.SeanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeanceRepository extends JpaRepository<SeanceEntity, Long> {
}
