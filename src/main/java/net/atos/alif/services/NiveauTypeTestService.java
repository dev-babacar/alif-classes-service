package net.atos.alif.services;

import net.atos.alif.dto.NiveauTypeTestDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link NiveauTypeTestDTO} objects.
 */
public interface NiveauTypeTestService {

    /**
     * Save a {@link NiveauTypeTestDTO} object
     * @param niveauTypeTestDTO The DTO object
     * @return  The stored {@link NiveauTypeTestDTO} object
	 */
    NiveauTypeTestDTO createNiveauTypeTest(NiveauTypeTestDTO niveauTypeTestDTO) throws Exception;

    /**
     * Find By id a {@link NiveauTypeTestDTO} object by its id
     * @param id The id of the {@link NiveauTypeTestDTO} object
     * @return The found {@link NiveauTypeTestDTO} object
     */
    NiveauTypeTestDTO findNiveauTypeTestById(Long id);

    /**
     * Find all {@link NiveauTypeTestDTO} objects
     * @return The list of {@link NiveauTypeTestDTO} objects
     */
    List<NiveauTypeTestDTO> findAllNiveauTypeTests();

    /**
     * Update a {@link NiveauTypeTestDTO} object
     * @param niveauTypeTestDTO The {@link NiveauTypeTestDTO} object
     * @return The updated {@link NiveauTypeTestDTO} object
     */
    NiveauTypeTestDTO updateNiveauTypeTest(NiveauTypeTestDTO niveauTypeTestDTO) throws Exception;

    /**
     * Delete a {@link NiveauTypeTestDTO} object
     * @param id The id of the {@link NiveauTypeTestDTO} object
     */
    void deleteNiveauTypeTest(Long id);

    /**
     * Check if a {@link NiveauTypeTestDTO} object exists
     * @param id The id of the {@link NiveauTypeTestDTO} object
     * @return True if the {@link NiveauTypeTestDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link NiveauTypeTestDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link NiveauTypeTestDTO} object
	 * @param niveauTypeTestDTO The DTO object
	 */
	void checkFields(NiveauTypeTestDTO niveauTypeTestDTO) throws Exception;
}
