package net.atos.alif.services;

import net.atos.alif.dto.TypeTestDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link TypeTestDTO} objects.
 */
public interface TypeTestService {

    /**
     * Save a {@link TypeTestDTO} object
     * @param typeTestDTO The DTO object
     * @return  The stored {@link TypeTestDTO} object
	 */
    TypeTestDTO createTypeTest(TypeTestDTO typeTestDTO) throws Exception;

    /**
     * Find By id a {@link TypeTestDTO} object by its id
     * @param id The id of the {@link TypeTestDTO} object
     * @return The found {@link TypeTestDTO} object
     */
    TypeTestDTO findTypeTestById(Long id);

    /**
     * Find all {@link TypeTestDTO} objects
     * @return The list of {@link TypeTestDTO} objects
     */
    List<TypeTestDTO> findAllTypeTests();

    /**
     * Update a {@link TypeTestDTO} object
     * @param typeTestDTO The {@link TypeTestDTO} object
     * @return The updated {@link TypeTestDTO} object
     */
    TypeTestDTO updateTypeTest(TypeTestDTO typeTestDTO) throws Exception;

    /**
     * Delete a {@link TypeTestDTO} object
     * @param id The id of the {@link TypeTestDTO} object
     */
    void deleteTypeTest(Long id);

    /**
     * Check if a {@link TypeTestDTO} object exists
     * @param id The id of the {@link TypeTestDTO} object
     * @return True if the {@link TypeTestDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link TypeTestDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link TypeTestDTO} object
	 * @param typeTestDTO The DTO object
	 */
	void checkFields(TypeTestDTO typeTestDTO) throws Exception;
}
