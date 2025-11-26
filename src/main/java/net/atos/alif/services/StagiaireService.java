package net.atos.alif.services;

import net.atos.alif.dto.StagiaireDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link StagiaireDTO} objects.
 */
public interface StagiaireService {

    /**
     * Save a {@link StagiaireDTO} object
     * @param stagiaireDTO The DTO object
     * @return  The stored {@link StagiaireDTO} object
	 */
    StagiaireDTO createStagiaire(StagiaireDTO stagiaireDTO) throws Exception;

    /**
     * Find By id a {@link StagiaireDTO} object by its id
     * @param id The id of the {@link StagiaireDTO} object
     * @return The found {@link StagiaireDTO} object
     */
    StagiaireDTO findStagiaireById(Long id);

    /**
     * Find all {@link StagiaireDTO} objects
     * @return The list of {@link StagiaireDTO} objects
     */
    List<StagiaireDTO> findAllStagiaires();

    /**
     * Update a {@link StagiaireDTO} object
     * @param stagiaireDTO The {@link StagiaireDTO} object
     * @return The updated {@link StagiaireDTO} object
     */
    StagiaireDTO updateStagiaire(StagiaireDTO stagiaireDTO) throws Exception;

    /**
     * Delete a {@link StagiaireDTO} object
     * @param id The id of the {@link StagiaireDTO} object
     */
    void deleteStagiaire(Long id);

    /**
     * Check if a {@link StagiaireDTO} object exists
     * @param id The id of the {@link StagiaireDTO} object
     * @return True if the {@link StagiaireDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link StagiaireDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link StagiaireDTO} object
	 * @param stagiaireDTO The DTO object
	 */
	void checkFields(StagiaireDTO stagiaireDTO) throws Exception;
}
