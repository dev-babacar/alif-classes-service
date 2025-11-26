package net.atos.alif.clients;

import net.atos.alif.clients.dto.SeancePersonnaliseeDTO;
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
 * Interface SeancePersonnaliseeFeignClient
 */
@FeignClient(name = "alif-apprenants-service", url = "http://localhost:8084")
public interface SeancePersonnaliseeFeignClient {

    String API_ROOT = "/api/v1/apprenants/SeancePersonnalisee";
	
	/**
	 * Create SeancePersonnalisee
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<SeancePersonnaliseeDTO> createSeancePersonnalisee(@RequestBody SeancePersonnaliseeDTO seancePersonnaliseeDTO);
	
	/**
	 * Update SeancePersonnalisee
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<SeancePersonnaliseeDTO> updateSeancePersonnalisee(@RequestBody SeancePersonnaliseeDTO seancePersonnaliseeDTO);
	
	/**
	 * Delete SeancePersonnalisee
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteSeancePersonnalisee(@PathVariable Long id);

	/**
	 * Find SeancePersonnalisee by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<SeancePersonnaliseeDTO> findSeancePersonnaliseeById(@PathVariable Long id);
	
	/**
	 * Find All SeancePersonnalisee
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<SeancePersonnaliseeDTO>> findAllSeancePersonnalisees();
}
