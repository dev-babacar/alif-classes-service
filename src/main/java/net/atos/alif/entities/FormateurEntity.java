package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import net.atos.alif.enums.StatutFormateur;
import java.util.List;
import java.util.ArrayList;
import net.atos.alif.entities.PersonneEntity;
// GLOBAL_ONE_TO_ONE_IMPORT
import net.atos.alif.entities.EvaluateurEntity;
import net.atos.alif.entities.StagiaireEntity;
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
 * A FormateurEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Formateur\"")
@PrimaryKeyJoinColumn(name = "\"ID_PERSONNE\"")
public class FormateurEntity extends PersonneEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Column(name="\"MATRICULE\"")
	private String matricule;

	@Enumerated(EnumType.STRING)
	@Column(name="\"STATUT\"")
	private StatutFormateur statut;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	@OneToOne(mappedBy = "formateurEntity")
	private EvaluateurEntity evaluateurEntity;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "\"ID_STAGIAIRE\"", referencedColumnName = "\"ID_PERSONNE\"")
	private StagiaireEntity stagiaireEntity;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "formateurEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<ClasseEntity> classeList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
