package net.atos.alif.services;

import net.atos.alif.dto.NiveauDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link NiveauDTO} objects.
 */
public interface NiveauService {

    /**
     * Save a {@link NiveauDTO} object
     * @param niveauDTO The DTO object
     * @return  The stored {@link NiveauDTO} object
	 */
    NiveauDTO createNiveau(NiveauDTO niveauDTO) throws Exception;

    /**
     * Find By id a {@link NiveauDTO} object by its id
     * @param id The id of the {@link NiveauDTO} object
     * @return The found {@link NiveauDTO} object
     */
    NiveauDTO findNiveauById(Long id);

    /**
     * Find all {@link NiveauDTO} objects
     * @return The list of {@link NiveauDTO} objects
     */
    List<NiveauDTO> findAllNiveaus();

    /**
     * Update a {@link NiveauDTO} object
     * @param niveauDTO The {@link NiveauDTO} object
     * @return The updated {@link NiveauDTO} object
     */
    NiveauDTO updateNiveau(NiveauDTO niveauDTO) throws Exception;

    /**
     * Delete a {@link NiveauDTO} object
     * @param id The id of the {@link NiveauDTO} object
     */
    void deleteNiveau(Long id);

    /**
     * Check if a {@link NiveauDTO} object exists
     * @param id The id of the {@link NiveauDTO} object
     * @return True if the {@link NiveauDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link NiveauDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link NiveauDTO} object
	 * @param niveauDTO The DTO object
	 */
	void checkFields(NiveauDTO niveauDTO) throws Exception;
}
