package net.atos.alif.services;

import net.atos.alif.dto.MensualiteDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link MensualiteDTO} objects.
 */
public interface MensualiteService {

    /**
     * Save a {@link MensualiteDTO} object
     * @param mensualiteDTO The DTO object
     * @return  The stored {@link MensualiteDTO} object
	 */
    MensualiteDTO createMensualite(MensualiteDTO mensualiteDTO) throws Exception;

    /**
     * Find By id a {@link MensualiteDTO} object by its id
     * @param id The id of the {@link MensualiteDTO} object
     * @return The found {@link MensualiteDTO} object
     */
    MensualiteDTO findMensualiteById(Long id);

    /**
     * Find all {@link MensualiteDTO} objects
     * @return The list of {@link MensualiteDTO} objects
     */
    List<MensualiteDTO> findAllMensualites();

    /**
     * Update a {@link MensualiteDTO} object
     * @param mensualiteDTO The {@link MensualiteDTO} object
     * @return The updated {@link MensualiteDTO} object
     */
    MensualiteDTO updateMensualite(MensualiteDTO mensualiteDTO) throws Exception;

    /**
     * Delete a {@link MensualiteDTO} object
     * @param id The id of the {@link MensualiteDTO} object
     */
    void deleteMensualite(Long id);

    /**
     * Check if a {@link MensualiteDTO} object exists
     * @param id The id of the {@link MensualiteDTO} object
     * @return True if the {@link MensualiteDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link MensualiteDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link MensualiteDTO} object
	 * @param mensualiteDTO The DTO object
	 */
	void checkFields(MensualiteDTO mensualiteDTO) throws Exception;
}
