package net.atos.alif.clients;

import net.atos.alif.clients.dto.FactureDTO;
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
 * Interface FactureFeignClient
 */
@FeignClient(name = "alif-facturations-service", url = "http://localhost:8085")
public interface FactureFeignClient {

    String API_ROOT = "/api/v1/facturations/Facture";
	
	/**
	 * Create Facture
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<FactureDTO> createFacture(@RequestBody FactureDTO factureDTO);
	
	/**
	 * Update Facture
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<FactureDTO> updateFacture(@RequestBody FactureDTO factureDTO);
	
	/**
	 * Delete Facture
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteFacture(@PathVariable Long id);

	/**
	 * Find Facture by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<FactureDTO> findFactureById(@PathVariable Long id);
	
	/**
	 * Find All Facture
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<FactureDTO>> findAllFactures();
}
