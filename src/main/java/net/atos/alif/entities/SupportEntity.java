package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import java.math.BigDecimal;
import java.lang.Short;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.entities.DeviseEntity;
import net.atos.alif.entities.ProgrammeEntity;
// GLOBAL_ONE_TO_MANY_IMPORT

// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A SupportEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Support\"")
public class SupportEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"LIBELLE\"")
	private String libelle;

	@Column(name="\"PRIX\"")
	private BigDecimal prix;

	@Column(name="\"QUANTITE_EN_STOCK\"")
	private Short quantiteEnStock;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_DEVISE\"")
	private DeviseEntity deviseEntity;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_PROGRAMME\"")
	private ProgrammeEntity programmeEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
	
}
