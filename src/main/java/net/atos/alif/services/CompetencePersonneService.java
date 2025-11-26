package net.atos.alif.services;

import net.atos.alif.dto.CompetencePersonneDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link CompetencePersonneDTO} objects.
 */
public interface CompetencePersonneService {

    /**
     * Save a {@link CompetencePersonneDTO} object
     * @param competencePersonneDTO The DTO object
     * @return  The stored {@link CompetencePersonneDTO} object
	 */
    CompetencePersonneDTO createCompetencePersonne(CompetencePersonneDTO competencePersonneDTO) throws Exception;

    /**
     * Find By id a {@link CompetencePersonneDTO} object by its id
     * @param id The id of the {@link CompetencePersonneDTO} object
     * @return The found {@link CompetencePersonneDTO} object
     */
    CompetencePersonneDTO findCompetencePersonneById(Long id);

    /**
     * Find all {@link CompetencePersonneDTO} objects
     * @return The list of {@link CompetencePersonneDTO} objects
     */
    List<CompetencePersonneDTO> findAllCompetencePersonnes();

    /**
     * Update a {@link CompetencePersonneDTO} object
     * @param competencePersonneDTO The {@link CompetencePersonneDTO} object
     * @return The updated {@link CompetencePersonneDTO} object
     */
    CompetencePersonneDTO updateCompetencePersonne(CompetencePersonneDTO competencePersonneDTO) throws Exception;

    /**
     * Delete a {@link CompetencePersonneDTO} object
     * @param id The id of the {@link CompetencePersonneDTO} object
     */
    void deleteCompetencePersonne(Long id);

    /**
     * Check if a {@link CompetencePersonneDTO} object exists
     * @param id The id of the {@link CompetencePersonneDTO} object
     * @return True if the {@link CompetencePersonneDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link CompetencePersonneDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link CompetencePersonneDTO} object
	 * @param competencePersonneDTO The DTO object
	 */
	void checkFields(CompetencePersonneDTO competencePersonneDTO) throws Exception;
}
