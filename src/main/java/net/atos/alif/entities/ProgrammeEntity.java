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

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.NiveauEntity;
import net.atos.alif.entities.ObjectifEntity;
import net.atos.alif.entities.SupportEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A ProgrammeEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Programme\"")
public class ProgrammeEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"TITRE\"")
	private String titre;

	@Column(name="\"DESCRIPTION\"")
	private String description;

	@Column(name="\"FRAIS_INSCRIPTION\"")
	private BigDecimal fraisInscription;

	@Column(name="\"DUREE\"")
	private String duree;

	@Column(name="\"UNITE_DUREE\"")
	private String uniteDuree;

	@Column(name="\"COMMENTAIRE_DUREE\"")
	private String commentaireDuree;

	@Column(name="\"NOMBRE_SEANCE\"")
	private String nombreSeance;

	@Column(name="\"DUREE_SEANCE\"")
	private String dureeSeance;

	@Column(name="\"COMMENTAIRE_DUREE_SEANCE\"")
	private String commentaireDureeSeance;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	@OneToOne
	//@JoinColumn(name = "\"ID_DEVISE\"")
	private DeviseEntity deviseEntity;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "programmeEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<NiveauEntity> niveauList = new ArrayList<>();

	@OneToMany(mappedBy = "programmeEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<ObjectifEntity> objectifList = new ArrayList<>();

	@OneToMany(mappedBy = "programmeEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<SupportEntity> supportList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
