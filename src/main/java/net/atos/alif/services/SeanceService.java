package net.atos.alif.services;

import net.atos.alif.dto.SeanceDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link SeanceDTO} objects.
 */
public interface SeanceService {

    /**
     * Save a {@link SeanceDTO} object
     * @param seanceDTO The DTO object
     * @return  The stored {@link SeanceDTO} object
	 */
    SeanceDTO createSeance(SeanceDTO seanceDTO) throws Exception;

    /**
     * Find By id a {@link SeanceDTO} object by its id
     * @param id The id of the {@link SeanceDTO} object
     * @return The found {@link SeanceDTO} object
     */
    SeanceDTO findSeanceById(Long id);

    /**
     * Find all {@link SeanceDTO} objects
     * @return The list of {@link SeanceDTO} objects
     */
    List<SeanceDTO> findAllSeances();

    /**
     * Update a {@link SeanceDTO} object
     * @param seanceDTO The {@link SeanceDTO} object
     * @return The updated {@link SeanceDTO} object
     */
    SeanceDTO updateSeance(SeanceDTO seanceDTO) throws Exception;

    /**
     * Delete a {@link SeanceDTO} object
     * @param id The id of the {@link SeanceDTO} object
     */
    void deleteSeance(Long id);

    /**
     * Check if a {@link SeanceDTO} object exists
     * @param id The id of the {@link SeanceDTO} object
     * @return True if the {@link SeanceDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link SeanceDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link SeanceDTO} object
	 * @param seanceDTO The DTO object
	 */
	void checkFields(SeanceDTO seanceDTO) throws Exception;
}
