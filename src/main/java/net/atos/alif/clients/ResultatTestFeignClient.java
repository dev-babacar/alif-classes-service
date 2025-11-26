package net.atos.alif.clients;

import net.atos.alif.clients.dto.ResultatTestDTO;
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
 * Interface ResultatTestFeignClient
 */
@FeignClient(name = "alif-apprenants-service", url = "http://localhost:8084")
public interface ResultatTestFeignClient {

    String API_ROOT = "/api/v1/apprenants/ResultatTest";
	
	/**
	 * Create ResultatTest
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<ResultatTestDTO> createResultatTest(@RequestBody ResultatTestDTO resultatTestDTO);
	
	/**
	 * Update ResultatTest
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<ResultatTestDTO> updateResultatTest(@RequestBody ResultatTestDTO resultatTestDTO);
	
	/**
	 * Delete ResultatTest
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteResultatTest(@PathVariable Long id);

	/**
	 * Find ResultatTest by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<ResultatTestDTO> findResultatTestById(@PathVariable Long id);
	
	/**
	 * Find All ResultatTest
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<ResultatTestDTO>> findAllResultatTests();
}
