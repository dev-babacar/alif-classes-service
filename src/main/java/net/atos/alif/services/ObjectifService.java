package net.atos.alif.services;

import net.atos.alif.dto.ObjectifDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link ObjectifDTO} objects.
 */
public interface ObjectifService {

    /**
     * Save a {@link ObjectifDTO} object
     * @param objectifDTO The DTO object
     * @return  The stored {@link ObjectifDTO} object
	 */
    ObjectifDTO createObjectif(ObjectifDTO objectifDTO) throws Exception;

    /**
     * Find By id a {@link ObjectifDTO} object by its id
     * @param id The id of the {@link ObjectifDTO} object
     * @return The found {@link ObjectifDTO} object
     */
    ObjectifDTO findObjectifById(Long id);

    /**
     * Find all {@link ObjectifDTO} objects
     * @return The list of {@link ObjectifDTO} objects
     */
    List<ObjectifDTO> findAllObjectifs();

    /**
     * Update a {@link ObjectifDTO} object
     * @param objectifDTO The {@link ObjectifDTO} object
     * @return The updated {@link ObjectifDTO} object
     */
    ObjectifDTO updateObjectif(ObjectifDTO objectifDTO) throws Exception;

    /**
     * Delete a {@link ObjectifDTO} object
     * @param id The id of the {@link ObjectifDTO} object
     */
    void deleteObjectif(Long id);

    /**
     * Check if a {@link ObjectifDTO} object exists
     * @param id The id of the {@link ObjectifDTO} object
     * @return True if the {@link ObjectifDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link ObjectifDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link ObjectifDTO} object
	 * @param objectifDTO The DTO object
	 */
	void checkFields(ObjectifDTO objectifDTO) throws Exception;
}
