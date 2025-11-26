package net.atos.alif.clients;

import net.atos.alif.clients.dto.RemiseDTO;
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
 * Interface RemiseFeignClient
 */
@FeignClient(name = "alif-apprenants-service", url = "http://localhost:8084")
public interface RemiseFeignClient {

    String API_ROOT = "/api/v1/apprenants/Remise";
	
	/**
	 * Create Remise
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<RemiseDTO> createRemise(@RequestBody RemiseDTO remiseDTO);
	
	/**
	 * Update Remise
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<RemiseDTO> updateRemise(@RequestBody RemiseDTO remiseDTO);
	
	/**
	 * Delete Remise
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteRemise(@PathVariable Long id);

	/**
	 * Find Remise by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<RemiseDTO> findRemiseById(@PathVariable Long id);
	
	/**
	 * Find All Remise
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<RemiseDTO>> findAllRemises();
}
