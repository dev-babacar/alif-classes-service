package net.atos.alif.repository;

import net.atos.alif.entities.FormateurEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormateurRepository extends JpaRepository<FormateurEntity, Long> {
}
