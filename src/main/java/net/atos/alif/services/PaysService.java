package net.atos.alif.services;

import net.atos.alif.dto.PaysDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link PaysDTO} objects.
 */
public interface PaysService {

    /**
     * Save a {@link PaysDTO} object
     * @param paysDTO The DTO object
     * @return  The stored {@link PaysDTO} object
	 */
    PaysDTO createPays(PaysDTO paysDTO) throws Exception;

    /**
     * Find By id a {@link PaysDTO} object by its id
     * @param id The id of the {@link PaysDTO} object
     * @return The found {@link PaysDTO} object
     */
    PaysDTO findPaysById(Long id);

    /**
     * Find all {@link PaysDTO} objects
     * @return The list of {@link PaysDTO} objects
     */
    List<PaysDTO> findAllPayss();

    /**
     * Update a {@link PaysDTO} object
     * @param paysDTO The {@link PaysDTO} object
     * @return The updated {@link PaysDTO} object
     */
    PaysDTO updatePays(PaysDTO paysDTO) throws Exception;

    /**
     * Delete a {@link PaysDTO} object
     * @param id The id of the {@link PaysDTO} object
     */
    void deletePays(Long id);

    /**
     * Check if a {@link PaysDTO} object exists
     * @param id The id of the {@link PaysDTO} object
     * @return True if the {@link PaysDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link PaysDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link PaysDTO} object
	 * @param paysDTO The DTO object
	 */
	void checkFields(PaysDTO paysDTO) throws Exception;
}
