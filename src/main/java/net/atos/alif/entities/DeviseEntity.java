package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT
import net.atos.alif.entities.NiveauEntity;
import net.atos.alif.entities.ProgrammeEntity;
import net.atos.alif.entities.PaysEntity;
// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.SupportEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;


/**
 * A DeviseEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Devise\"")
public class DeviseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"CODE\"")
	private String code;

	@Column(name="\"LIBELLE\"")
	private String libelle;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
/*	@JsonIgnore
	@OneToOne(mappedBy = "deviseEntity",  fetch = FetchType.LAZY) //cascade = CascadeType.ALL,*/
	@Transient
	private NiveauEntity niveauEntity;

/*	@JsonIgnore
	@OneToOne(mappedBy = "deviseEntity", fetch = FetchType.LAZY) //cascade = CascadeType.ALL,*/
	@Transient
	private ProgrammeEntity programmeEntity;

	@OneToOne
	@JoinColumn(name = "\"ID_PAYS\"")
	private PaysEntity paysEntity;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "deviseEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<SupportEntity> supportList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
