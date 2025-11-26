package net.atos.alif.services;

import net.atos.alif.dto.EvaluateurDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link EvaluateurDTO} objects.
 */
public interface EvaluateurService {

    /**
     * Save a {@link EvaluateurDTO} object
     * @param evaluateurDTO The DTO object
     * @return  The stored {@link EvaluateurDTO} object
	 */
    EvaluateurDTO createEvaluateur(EvaluateurDTO evaluateurDTO) throws Exception;

    /**
     * Find By id a {@link EvaluateurDTO} object by its id
     * @param id The id of the {@link EvaluateurDTO} object
     * @return The found {@link EvaluateurDTO} object
     */
    EvaluateurDTO findEvaluateurById(Long id);

    /**
     * Find all {@link EvaluateurDTO} objects
     * @return The list of {@link EvaluateurDTO} objects
     */
    List<EvaluateurDTO> findAllEvaluateurs();

    /**
     * Update a {@link EvaluateurDTO} object
     * @param evaluateurDTO The {@link EvaluateurDTO} object
     * @return The updated {@link EvaluateurDTO} object
     */
    EvaluateurDTO updateEvaluateur(EvaluateurDTO evaluateurDTO) throws Exception;

    /**
     * Delete a {@link EvaluateurDTO} object
     * @param id The id of the {@link EvaluateurDTO} object
     */
    void deleteEvaluateur(Long id);

    /**
     * Check if a {@link EvaluateurDTO} object exists
     * @param id The id of the {@link EvaluateurDTO} object
     * @return True if the {@link EvaluateurDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link EvaluateurDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link EvaluateurDTO} object
	 * @param evaluateurDTO The DTO object
	 */
	void checkFields(EvaluateurDTO evaluateurDTO) throws Exception;
}
