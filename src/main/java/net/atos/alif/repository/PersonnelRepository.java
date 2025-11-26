package net.atos.alif.repository;

import net.atos.alif.entities.PersonnelEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonnelRepository extends JpaRepository<PersonnelEntity, Long> {
}
