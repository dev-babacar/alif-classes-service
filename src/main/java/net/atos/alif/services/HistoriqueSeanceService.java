package net.atos.alif.services;

import net.atos.alif.dto.HistoriqueSeanceDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link HistoriqueSeanceDTO} objects.
 */
public interface HistoriqueSeanceService {

    /**
     * Save a {@link HistoriqueSeanceDTO} object
     * @param historiqueSeanceDTO The DTO object
     * @return  The stored {@link HistoriqueSeanceDTO} object
	 */
    HistoriqueSeanceDTO createHistoriqueSeance(HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception;

    /**
     * Find By id a {@link HistoriqueSeanceDTO} object by its id
     * @param id The id of the {@link HistoriqueSeanceDTO} object
     * @return The found {@link HistoriqueSeanceDTO} object
     */
    HistoriqueSeanceDTO findHistoriqueSeanceById(Long id);

    /**
     * Find all {@link HistoriqueSeanceDTO} objects
     * @return The list of {@link HistoriqueSeanceDTO} objects
     */
    List<HistoriqueSeanceDTO> findAllHistoriqueSeances();

    /**
     * Update a {@link HistoriqueSeanceDTO} object
     * @param historiqueSeanceDTO The {@link HistoriqueSeanceDTO} object
     * @return The updated {@link HistoriqueSeanceDTO} object
     */
    HistoriqueSeanceDTO updateHistoriqueSeance(HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception;

    /**
     * Delete a {@link HistoriqueSeanceDTO} object
     * @param id The id of the {@link HistoriqueSeanceDTO} object
     */
    void deleteHistoriqueSeance(Long id);

    /**
     * Check if a {@link HistoriqueSeanceDTO} object exists
     * @param id The id of the {@link HistoriqueSeanceDTO} object
     * @return True if the {@link HistoriqueSeanceDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link HistoriqueSeanceDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link HistoriqueSeanceDTO} object
	 * @param historiqueSeanceDTO The DTO object
	 */
	void checkFields(HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception;
}
