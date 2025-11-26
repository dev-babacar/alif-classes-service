package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.util.List;
import java.util.ArrayList;
import net.atos.alif.entities.PersonneEntity;
// GLOBAL_ONE_TO_ONE_IMPORT
import net.atos.alif.entities.FormateurEntity;
// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.ClasseEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A StagiaireEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Stagiaire\"")
@PrimaryKeyJoinColumn(name = "\"ID_PERSONNE\"")
public class StagiaireEntity extends PersonneEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Column(name="\"MATRICULE\"")
	private String matricule;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	@OneToOne(mappedBy = "stagiaireEntity")
	private FormateurEntity formateurEntity;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "stagiaireEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<ClasseEntity> classeList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
