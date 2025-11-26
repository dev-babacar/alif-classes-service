package net.atos.alif.services;

import net.atos.alif.dto.CompteUtilisateurDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link CompteUtilisateurDTO} objects.
 */
public interface CompteUtilisateurService {

    /**
     * Save a {@link CompteUtilisateurDTO} object
     * @param compteUtilisateurDTO The DTO object
     * @return  The stored {@link CompteUtilisateurDTO} object
	 */
    CompteUtilisateurDTO createCompteUtilisateur(CompteUtilisateurDTO compteUtilisateurDTO) throws Exception;

    /**
     * Find By id a {@link CompteUtilisateurDTO} object by its id
     * @param id The id of the {@link CompteUtilisateurDTO} object
     * @return The found {@link CompteUtilisateurDTO} object
     */
    CompteUtilisateurDTO findCompteUtilisateurById(Long id);

    /**
     * Find all {@link CompteUtilisateurDTO} objects
     * @return The list of {@link CompteUtilisateurDTO} objects
     */
    List<CompteUtilisateurDTO> findAllCompteUtilisateurs();

    /**
     * Update a {@link CompteUtilisateurDTO} object
     * @param compteUtilisateurDTO The {@link CompteUtilisateurDTO} object
     * @return The updated {@link CompteUtilisateurDTO} object
     */
    CompteUtilisateurDTO updateCompteUtilisateur(CompteUtilisateurDTO compteUtilisateurDTO) throws Exception;

    /**
     * Delete a {@link CompteUtilisateurDTO} object
     * @param id The id of the {@link CompteUtilisateurDTO} object
     */
    void deleteCompteUtilisateur(Long id);

    /**
     * Check if a {@link CompteUtilisateurDTO} object exists
     * @param id The id of the {@link CompteUtilisateurDTO} object
     * @return True if the {@link CompteUtilisateurDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link CompteUtilisateurDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link CompteUtilisateurDTO} object
	 * @param compteUtilisateurDTO The DTO object
	 */
	void checkFields(CompteUtilisateurDTO compteUtilisateurDTO) throws Exception;
}
