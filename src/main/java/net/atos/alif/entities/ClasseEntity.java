package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.util.Date;
import net.atos.alif.enums.StatutClasse;
import net.atos.alif.enums.ModeClasse;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT
import net.atos.alif.entities.ClasseEntity;
// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.entities.NiveauEntity;
import net.atos.alif.entities.StagiaireEntity;
import net.atos.alif.entities.FormateurEntity;
// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.SeanceEntity;
import net.atos.alif.entities.MensualiteEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A ClasseEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Classe\"")
public class ClasseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"CODE\"")
	private String code;

	@Column(name="\"DATE_DEBUT\"")
	private Date dateDebut;

	@Column(name="\"DATE_FIN\"")
	private Date dateFin;

	@Enumerated(EnumType.STRING)
	@Column(name="\"STATUT\"")
	private StatutClasse statut;

	@Enumerated(EnumType.STRING)
	@Column(name="\"MODE\"")
	private ModeClasse mode;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "\"ID_CLASSE_PRECEDENTE\"", referencedColumnName = "\"ID\"")
	private ClasseEntity classePrecedenteEntity;

	@Column(name = "\"ID_CLASSE_PERSONNALISEE\"")
	private Long classePersonnaliseeId;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_NIVEAU\"")
	private NiveauEntity niveauEntity;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_STAGIAIRE\"")
	private StagiaireEntity stagiaireEntity;

	//@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_FORMATEUR\"")
	private FormateurEntity formateurEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "classeEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<SeanceEntity> seanceList = new ArrayList<>();

	@OneToMany(mappedBy = "classeEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<MensualiteEntity> mensualiteList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
