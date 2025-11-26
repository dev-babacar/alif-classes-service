package net.atos.alif.repository;

import net.atos.alif.entities.ObjectifEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ObjectifRepository extends JpaRepository<ObjectifEntity, Long> {
}
