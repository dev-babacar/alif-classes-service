package net.atos.alif.repository;

import net.atos.alif.entities.ProgrammeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgrammeRepository extends JpaRepository<ProgrammeEntity, Long> {
}
