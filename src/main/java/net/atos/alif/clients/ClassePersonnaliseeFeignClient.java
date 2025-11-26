package net.atos.alif.clients;

import net.atos.alif.clients.dto.ClassePersonnaliseeDTO;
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
 * Interface ClassePersonnaliseeFeignClient
 */
@FeignClient(name = "alif-apprenants-service", url = "http://localhost:8084")
public interface ClassePersonnaliseeFeignClient {

    String API_ROOT = "/api/v1/apprenants/ClassePersonnalisee";
	
	/**
	 * Create ClassePersonnalisee
	 * @generated
	 */	
	@PostMapping(API_ROOT)
    ResponseEntity<ClassePersonnaliseeDTO> createClassePersonnalisee(@RequestBody ClassePersonnaliseeDTO classePersonnaliseeDTO);
	
	/**
	 * Update ClassePersonnalisee
	 * @generated
	 */	
	@PutMapping(API_ROOT)
    ResponseEntity<ClassePersonnaliseeDTO> updateClassePersonnalisee(@RequestBody ClassePersonnaliseeDTO classePersonnaliseeDTO);
	
	/**
	 * Delete ClassePersonnalisee
	 * @generated
	 */
	@DeleteMapping(API_ROOT + "/{id}")
    void deleteClassePersonnalisee(@PathVariable Long id);

	/**
	 * Find ClassePersonnalisee by Id
	 * @generated
	 */
    @GetMapping(API_ROOT + "/{id}")
    ResponseEntity<ClassePersonnaliseeDTO> findClassePersonnaliseeById(@PathVariable Long id);
	
	/**
	 * Find All ClassePersonnalisee
	 * @generated
	 */
	@GetMapping(API_ROOT)
    ResponseEntity<List<ClassePersonnaliseeDTO>> findAllClassePersonnalisees();
}
