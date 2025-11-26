package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.util.Date;
import net.atos.alif.dto.PersonneDTO;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT

/**
 * A PersonnelDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class PersonnelDTO extends PersonneDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private String matricule;

	private String poste;

	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
		
}
