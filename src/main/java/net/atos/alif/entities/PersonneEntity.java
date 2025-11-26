package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.util.Date;
import net.atos.alif.enums.NumeroWhatsapp;
import net.atos.alif.enums.Sexe;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT
import net.atos.alif.entities.CompteUtilisateurEntity;
// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.CompetencePersonneEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A PersonneEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Personne\"")
@Inheritance(strategy = InheritanceType.JOINED)
public class PersonneEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"NOM\"")
	private String nom;

	@Column(name="\"PRENOM\"")
	private String prenom;

	@Column(name="\"ADRESSE\"")
	private String adresse;

	@Column(name="\"EMAIL_PRINCIPAL\"")
	private String emailPrincipal;

	@Column(name="\"EMAIL_SECONDAIRE\"")
	private String emailSecondaire;

	@Column(name="\"TELEPHONE_PRINCIPAL\"")
	private String telephonePrincipal;

	@Column(name="\"TELEPHONE_SECONDAIRE\"")
	private String telephoneSecondaire;

	@Column(name="\"DATE_NAISSANCE\"")
	@Temporal(TemporalType.DATE)
	private Date dateNaissance;

	@Enumerated(EnumType.STRING)
	@Column(name="\"NUMERO_WHATSAPP\"")
	private NumeroWhatsapp numeroWhatsapp;

	@Enumerated(EnumType.STRING)
	@Column(name="\"SEXE\"")
	private Sexe sexe;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	@OneToOne(mappedBy = "personneEntity")
	private CompteUtilisateurEntity compteUtilisateurEntity;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "personneEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<CompetencePersonneEntity> competencePersonneList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
