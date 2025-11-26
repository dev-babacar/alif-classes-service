package net.atos.alif.services;

import net.atos.alif.dto.DeviseDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link DeviseDTO} objects.
 */
public interface DeviseService {

    /**
     * Save a {@link DeviseDTO} object
     * @param deviseDTO The DTO object
     * @return  The stored {@link DeviseDTO} object
	 */
    DeviseDTO createDevise(DeviseDTO deviseDTO) throws Exception;

    /**
     * Find By id a {@link DeviseDTO} object by its id
     * @param id The id of the {@link DeviseDTO} object
     * @return The found {@link DeviseDTO} object
     */
    DeviseDTO findDeviseById(Long id);

    /**
     * Find all {@link DeviseDTO} objects
     * @return The list of {@link DeviseDTO} objects
     */
    List<DeviseDTO> findAllDevises();

    /**
     * Update a {@link DeviseDTO} object
     * @param deviseDTO The {@link DeviseDTO} object
     * @return The updated {@link DeviseDTO} object
     */
    DeviseDTO updateDevise(DeviseDTO deviseDTO) throws Exception;

    /**
     * Delete a {@link DeviseDTO} object
     * @param id The id of the {@link DeviseDTO} object
     */
    void deleteDevise(Long id);

    /**
     * Check if a {@link DeviseDTO} object exists
     * @param id The id of the {@link DeviseDTO} object
     * @return True if the {@link DeviseDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link DeviseDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link DeviseDTO} object
	 * @param deviseDTO The DTO object
	 */
	void checkFields(DeviseDTO deviseDTO) throws Exception;
}
