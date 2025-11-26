package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.util.Date;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.entities.ProgrammeEntity;
// GLOBAL_ONE_TO_MANY_IMPORT

// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A ObjectifEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Objectif\"")
public class ObjectifEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"LIBELLE\"")
	private String libelle;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_PROGRAMME\"")
	private ProgrammeEntity programmeEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
	
}
