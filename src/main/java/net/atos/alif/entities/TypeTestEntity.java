package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import net.atos.alif.enums.ModeTest;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.NiveauTypeTestEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A TypeTestEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"TypeTest\"")
public class TypeTestEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Column(name="\"LIBELLE\"")
	private String libelle;

	@Enumerated(EnumType.STRING)
	@Column(name="\"MODE_TEST\"")
	private ModeTest modeTest;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "typeTestEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<NiveauTypeTestEntity> niveauTypeTestList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
