package net.atos.alif.services;

import net.atos.alif.dto.SupportDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link SupportDTO} objects.
 */
public interface SupportService {

    /**
     * Save a {@link SupportDTO} object
     * @param supportDTO The DTO object
     * @return  The stored {@link SupportDTO} object
	 */
    SupportDTO createSupport(SupportDTO supportDTO) throws Exception;

    /**
     * Find By id a {@link SupportDTO} object by its id
     * @param id The id of the {@link SupportDTO} object
     * @return The found {@link SupportDTO} object
     */
    SupportDTO findSupportById(Long id);

    /**
     * Find all {@link SupportDTO} objects
     * @return The list of {@link SupportDTO} objects
     */
    List<SupportDTO> findAllSupports();

    /**
     * Update a {@link SupportDTO} object
     * @param supportDTO The {@link SupportDTO} object
     * @return The updated {@link SupportDTO} object
     */
    SupportDTO updateSupport(SupportDTO supportDTO) throws Exception;

    /**
     * Delete a {@link SupportDTO} object
     * @param id The id of the {@link SupportDTO} object
     */
    void deleteSupport(Long id);

    /**
     * Check if a {@link SupportDTO} object exists
     * @param id The id of the {@link SupportDTO} object
     * @return True if the {@link SupportDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link SupportDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link SupportDTO} object
	 * @param supportDTO The DTO object
	 */
	void checkFields(SupportDTO supportDTO) throws Exception;
}
