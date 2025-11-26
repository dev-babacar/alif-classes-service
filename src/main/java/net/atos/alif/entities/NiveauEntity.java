package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT
import net.atos.alif.entities.DeviseEntity;
// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.entities.ProgrammeEntity;
// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.ClasseEntity;
import net.atos.alif.entities.NiveauTypeTestEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A NiveauEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Niveau\"")
public class NiveauEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"CODE\"")
	private String code;

	@Column(name="\"FRAIS_INSCRIPTION\"")
	private BigDecimal fraisInscription;

	@Column(name="\"MENSUALITE\"")
	private BigDecimal mensualite;

	@Column(name="\"PREREQUIS\"")
	private String prerequis;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	@OneToOne
	//@JoinColumn(name = "\"ID_DEVISE\"")
	private DeviseEntity deviseEntity;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_PROGRAMME\"")
	private ProgrammeEntity programmeEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "niveauEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<ClasseEntity> classeList = new ArrayList<>();

	@OneToMany(mappedBy = "niveauEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<NiveauTypeTestEntity> niveauTypeTestList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
