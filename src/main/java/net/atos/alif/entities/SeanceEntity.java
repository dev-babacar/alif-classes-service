package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.sql.Time;
import net.atos.alif.enums.TypeSeance;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.entities.ClasseEntity;
// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.HistoriqueSeanceEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A SeanceEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Seance\"")
public class SeanceEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"JOUR\"")
	private String jour;

	@Column(name="\"HEURE_DEBUT\"")
	private Time heureDebut;

	@Column(name="\"HEURE_FIN\"")
	private Time heureFin;

	@Enumerated(EnumType.STRING)
	@Column(name="\"TYPE_SEANCE\"")
	private TypeSeance typeSeance;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_CLASSE\"")
	private ClasseEntity classeEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "seanceEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<HistoriqueSeanceEntity> historiqueSeanceList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
