package net.atos.alif.clients;

import net.atos.alif.clients.dto.OperationFactureDTO;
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
 * Interface OperationFactureFeignClient
 */
@FeignClient(name = "alif-facturations-service", url = "http://localhost:8085")
public interface OperationFactureFeignClient {

    String API_ROOT = "/api/v1/facturations/OperationFacture";
	
	/**
	 * Create OperationFacture
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<OperationFactureDTO> createOperationFacture(@RequestBody OperationFactureDTO operationFactureDTO);
	
	/**
	 * Update OperationFacture
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<OperationFactureDTO> updateOperationFacture(@RequestBody OperationFactureDTO operationFactureDTO);
	
	/**
	 * Delete OperationFacture
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteOperationFacture(@PathVariable Long id);

	/**
	 * Find OperationFacture by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<OperationFactureDTO> findOperationFactureById(@PathVariable Long id);
	
	/**
	 * Find All OperationFacture
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<OperationFactureDTO>> findAllOperationFactures();
}
