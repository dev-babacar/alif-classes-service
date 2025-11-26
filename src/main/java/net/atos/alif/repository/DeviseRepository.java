package net.atos.alif.repository;

import net.atos.alif.entities.DeviseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviseRepository extends JpaRepository<DeviseEntity, Long> {
}
