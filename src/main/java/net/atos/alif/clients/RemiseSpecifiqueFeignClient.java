package net.atos.alif.clients;

import net.atos.alif.clients.dto.RemiseSpecifiqueDTO;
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
 * Interface RemiseSpecifiqueFeignClient
 */
@FeignClient(name = "alif-apprenants-service", url = "http://localhost:8084")
public interface RemiseSpecifiqueFeignClient {

    String API_ROOT = "/api/v1/apprenants/RemiseSpecifique";
	
	/**
	 * Create RemiseSpecifique
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<RemiseSpecifiqueDTO> createRemiseSpecifique(@RequestBody RemiseSpecifiqueDTO remiseSpecifiqueDTO);
	
	/**
	 * Update RemiseSpecifique
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<RemiseSpecifiqueDTO> updateRemiseSpecifique(@RequestBody RemiseSpecifiqueDTO remiseSpecifiqueDTO);
	
	/**
	 * Delete RemiseSpecifique
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteRemiseSpecifique(@PathVariable Long id);

	/**
	 * Find RemiseSpecifique by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<RemiseSpecifiqueDTO> findRemiseSpecifiqueById(@PathVariable Long id);
	
	/**
	 * Find All RemiseSpecifique
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<RemiseSpecifiqueDTO>> findAllRemiseSpecifiques();
}
