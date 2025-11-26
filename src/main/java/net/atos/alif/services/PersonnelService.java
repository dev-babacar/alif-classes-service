package net.atos.alif.services;

import net.atos.alif.dto.PersonnelDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link PersonnelDTO} objects.
 */
public interface PersonnelService {

    /**
     * Save a {@link PersonnelDTO} object
     * @param personnelDTO The DTO object
     * @return  The stored {@link PersonnelDTO} object
	 */
    PersonnelDTO createPersonnel(PersonnelDTO personnelDTO) throws Exception;

    /**
     * Find By id a {@link PersonnelDTO} object by its id
     * @param id The id of the {@link PersonnelDTO} object
     * @return The found {@link PersonnelDTO} object
     */
    PersonnelDTO findPersonnelById(Long id);

    /**
     * Find all {@link PersonnelDTO} objects
     * @return The list of {@link PersonnelDTO} objects
     */
    List<PersonnelDTO> findAllPersonnels();

    /**
     * Update a {@link PersonnelDTO} object
     * @param personnelDTO The {@link PersonnelDTO} object
     * @return The updated {@link PersonnelDTO} object
     */
    PersonnelDTO updatePersonnel(PersonnelDTO personnelDTO) throws Exception;

    /**
     * Delete a {@link PersonnelDTO} object
     * @param id The id of the {@link PersonnelDTO} object
     */
    void deletePersonnel(Long id);

    /**
     * Check if a {@link PersonnelDTO} object exists
     * @param id The id of the {@link PersonnelDTO} object
     * @return True if the {@link PersonnelDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link PersonnelDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link PersonnelDTO} object
	 * @param personnelDTO The DTO object
	 */
	void checkFields(PersonnelDTO personnelDTO) throws Exception;
}
