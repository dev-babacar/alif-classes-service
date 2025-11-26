package net.atos.alif.clients;

import net.atos.alif.clients.dto.InscriptionClasseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

/**
 * Interface InscriptionClasseFeignClient
 */
@FeignClient(name = "alif-apprenants-service", url = "http://localhost:8084")
public interface InscriptionClasseFeignClient {

    String API_ROOT = "/api/v1/apprenants/InscriptionClasse";
	
	/**
	 * Create InscriptionClasse
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<InscriptionClasseDTO> createInscriptionClasse(@RequestBody InscriptionClasseDTO inscriptionClasseDTO);
	
	/**
	 * Update InscriptionClasse
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<InscriptionClasseDTO> updateInscriptionClasse(@RequestBody InscriptionClasseDTO inscriptionClasseDTO);
	
	/**
	 * Delete InscriptionClasse
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteInscriptionClasse(@PathVariable Long id);

	/**
	 * Find InscriptionClasse by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<InscriptionClasseDTO> findInscriptionClasseById(@PathVariable Long id);
	
	/**
	 * Find All InscriptionClasse
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<InscriptionClasseDTO>> findAllInscriptionClasses();
}
