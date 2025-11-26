package net.atos.alif.services;

import net.atos.alif.dto.PersonneDTO;

import java.util.List;
import java.lang.Exception;
import java.util.Optional;

/**
 * Service for managing {@link PersonneDTO} objects.
 */
public interface PersonneService {

    /**
     * Save a {@link PersonneDTO} object
     * @param personneDTO The DTO object
     * @return  The stored {@link PersonneDTO} object
	 */
    PersonneDTO createPersonne(PersonneDTO personneDTO) throws Exception;

    /**
     * Find By id a {@link PersonneDTO} object by its id
     * @param id The id of the {@link PersonneDTO} object
     * @return The found {@link PersonneDTO} object
     */
    PersonneDTO findPersonneById(Long id);

    /**
     * Find all {@link PersonneDTO} objects
     * @return The list of {@link PersonneDTO} objects
     */
    List<PersonneDTO> findAllPersonnes();

    /**
     * Update a {@link PersonneDTO} object
     * @param personneDTO The {@link PersonneDTO} object
     * @return The updated {@link PersonneDTO} object
     */
    PersonneDTO updatePersonne(PersonneDTO personneDTO) throws Exception;

    /**
     * Delete a {@link PersonneDTO} object
     * @param id The id of the {@link PersonneDTO} object
     */
    void deletePersonne(Long id);

    /**
     * Check if a {@link PersonneDTO} object exists
     * @param id The id of the {@link PersonneDTO} object
     * @return True if the {@link PersonneDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link PersonneDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link PersonneDTO} object
	 * @param personneDTO The DTO object
	 */
	void checkFields(PersonneDTO personneDTO) throws Exception;

    // Start user code
    List<PersonneDTO> findPersonneByNomPrenom(String nom, String prenom);
    List<PersonneDTO> findPersonneByDateNaissance(String dateNaissance);

    List<PersonneDTO> findPersonneByNom(String nom);
    List<PersonneDTO> findPersonneByPrenom(String prenom);

    // end user code
}
