package net.atos.alif.services;

import net.atos.alif.dto.FormateurDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link FormateurDTO} objects.
 */
public interface FormateurService {

    /**
     * Save a {@link FormateurDTO} object
     * @param formateurDTO The DTO object
     * @return  The stored {@link FormateurDTO} object
	 */
    FormateurDTO createFormateur(FormateurDTO formateurDTO) throws Exception;

    /**
     * Find By id a {@link FormateurDTO} object by its id
     * @param id The id of the {@link FormateurDTO} object
     * @return The found {@link FormateurDTO} object
     */
    FormateurDTO findFormateurById(Long id);

    /**
     * Find all {@link FormateurDTO} objects
     * @return The list of {@link FormateurDTO} objects
     */
    List<FormateurDTO> findAllFormateurs();

    /**
     * Update a {@link FormateurDTO} object
     * @param formateurDTO The {@link FormateurDTO} object
     * @return The updated {@link FormateurDTO} object
     */
    FormateurDTO updateFormateur(FormateurDTO formateurDTO) throws Exception;

    /**
     * Delete a {@link FormateurDTO} object
     * @param id The id of the {@link FormateurDTO} object
     */
    void deleteFormateur(Long id);

    /**
     * Check if a {@link FormateurDTO} object exists
     * @param id The id of the {@link FormateurDTO} object
     * @return True if the {@link FormateurDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link FormateurDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link FormateurDTO} object
	 * @param formateurDTO The DTO object
	 */
	void checkFields(FormateurDTO formateurDTO) throws Exception;
}
