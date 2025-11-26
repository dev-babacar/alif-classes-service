package net.atos.alif.services;

import net.atos.alif.dto.ProgrammeDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link ProgrammeDTO} objects.
 */
public interface ProgrammeService {

    /**
     * Save a {@link ProgrammeDTO} object
     * @param programmeDTO The DTO object
     * @return  The stored {@link ProgrammeDTO} object
	 */
    ProgrammeDTO createProgramme(ProgrammeDTO programmeDTO) throws Exception;

    /**
     * Find By id a {@link ProgrammeDTO} object by its id
     * @param id The id of the {@link ProgrammeDTO} object
     * @return The found {@link ProgrammeDTO} object
     */
    ProgrammeDTO findProgrammeById(Long id);

    /**
     * Find all {@link ProgrammeDTO} objects
     * @return The list of {@link ProgrammeDTO} objects
     */
    List<ProgrammeDTO> findAllProgrammes();

    /**
     * Update a {@link ProgrammeDTO} object
     * @param programmeDTO The {@link ProgrammeDTO} object
     * @return The updated {@link ProgrammeDTO} object
     */
    ProgrammeDTO updateProgramme(ProgrammeDTO programmeDTO) throws Exception;

    /**
     * Delete a {@link ProgrammeDTO} object
     * @param id The id of the {@link ProgrammeDTO} object
     */
    void deleteProgramme(Long id);

    /**
     * Check if a {@link ProgrammeDTO} object exists
     * @param id The id of the {@link ProgrammeDTO} object
     * @return True if the {@link ProgrammeDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link ProgrammeDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link ProgrammeDTO} object
	 * @param programmeDTO The DTO object
	 */
	void checkFields(ProgrammeDTO programmeDTO) throws Exception;
}
