package net.atos.alif.repository;

import net.atos.alif.entities.NiveauTypeTestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NiveauTypeTestRepository extends JpaRepository<NiveauTypeTestEntity, Long> {
}
