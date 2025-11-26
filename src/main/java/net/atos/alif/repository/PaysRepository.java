package net.atos.alif.repository;

import net.atos.alif.entities.PaysEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaysRepository extends JpaRepository<PaysEntity, Long> {
}
