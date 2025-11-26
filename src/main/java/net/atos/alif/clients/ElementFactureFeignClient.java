package net.atos.alif.clients;

import net.atos.alif.clients.dto.ElementFactureDTO;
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
 * Interface ElementFactureFeignClient
 */
@FeignClient(name = "alif-facturations-service", url = "http://localhost:8085")
public interface ElementFactureFeignClient {

    String API_ROOT = "/api/v1/facturations/ElementFacture";
	
	/**
	 * Create ElementFacture
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<ElementFactureDTO> createElementFacture(@RequestBody ElementFactureDTO elementFactureDTO);
	
	/**
	 * Update ElementFacture
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<ElementFactureDTO> updateElementFacture(@RequestBody ElementFactureDTO elementFactureDTO);
	
	/**
	 * Delete ElementFacture
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteElementFacture(@PathVariable Long id);

	/**
	 * Find ElementFacture by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<ElementFactureDTO> findElementFactureById(@PathVariable Long id);
	
	/**
	 * Find All ElementFacture
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<ElementFactureDTO>> findAllElementFactures();
}
