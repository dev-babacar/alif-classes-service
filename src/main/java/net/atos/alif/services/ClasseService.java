package net.atos.alif.services;

import net.atos.alif.dto.ClasseDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link ClasseDTO} objects.
 */
public interface ClasseService {

    /**
     * Save a {@link ClasseDTO} object
     * @param classeDTO The DTO object
     * @return  The stored {@link ClasseDTO} object
	 */
    ClasseDTO createClasse(ClasseDTO classeDTO) throws Exception;

    /**
     * Find By id a {@link ClasseDTO} object by its id
     * @param id The id of the {@link ClasseDTO} object
     * @return The found {@link ClasseDTO} object
     */
    ClasseDTO findClasseById(Long id);

    /**
     * Find all {@link ClasseDTO} objects
     * @return The list of {@link ClasseDTO} objects
     */
    List<ClasseDTO> findAllClasses();

    /**
     * Update a {@link ClasseDTO} object
     * @param classeDTO The {@link ClasseDTO} object
     * @return The updated {@link ClasseDTO} object
     */
    ClasseDTO updateClasse(ClasseDTO classeDTO) throws Exception;

    /**
     * Delete a {@link ClasseDTO} object
     * @param id The id of the {@link ClasseDTO} object
     */
    void deleteClasse(Long id);

    /**
     * Check if a {@link ClasseDTO} object exists
     * @param id The id of the {@link ClasseDTO} object
     * @return True if the {@link ClasseDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link ClasseDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link ClasseDTO} object
	 * @param classeDTO The DTO object
	 */
	void checkFields(ClasseDTO classeDTO) throws Exception;
}
