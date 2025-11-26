package net.atos.alif.services;

import net.atos.alif.dto.CompetenceDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link CompetenceDTO} objects.
 */
public interface CompetenceService {

    /**
     * Save a {@link CompetenceDTO} object
     * @param competenceDTO The DTO object
     * @return  The stored {@link CompetenceDTO} object
	 */
    CompetenceDTO createCompetence(CompetenceDTO competenceDTO) throws Exception;

    /**
     * Find By id a {@link CompetenceDTO} object by its id
     * @param id The id of the {@link CompetenceDTO} object
     * @return The found {@link CompetenceDTO} object
     */
    CompetenceDTO findCompetenceById(Long id);

    /**
     * Find all {@link CompetenceDTO} objects
     * @return The list of {@link CompetenceDTO} objects
     */
    List<CompetenceDTO> findAllCompetences();

    /**
     * Update a {@link CompetenceDTO} object
     * @param competenceDTO The {@link CompetenceDTO} object
     * @return The updated {@link CompetenceDTO} object
     */
    CompetenceDTO updateCompetence(CompetenceDTO competenceDTO) throws Exception;

    /**
     * Delete a {@link CompetenceDTO} object
     * @param id The id of the {@link CompetenceDTO} object
     */
    void deleteCompetence(Long id);

    /**
     * Check if a {@link CompetenceDTO} object exists
     * @param id The id of the {@link CompetenceDTO} object
     * @return True if the {@link CompetenceDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link CompetenceDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link CompetenceDTO} object
	 * @param competenceDTO The DTO object
	 */
	void checkFields(CompetenceDTO competenceDTO) throws Exception;
}
