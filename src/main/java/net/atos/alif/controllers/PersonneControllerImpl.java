package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.PersonneController;
import net.atos.alif.dto.PersonneDTO;
import net.atos.alif.repository.PersonneRepository;
import net.atos.alif.services.PersonneService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Optional;

@Slf4j
@AllArgsConstructor
@RestController
public class PersonneControllerImpl implements PersonneController {

    private final PersonneService personneService;
    private final PersonneRepository personneRepository;

    @Override
    public ResponseEntity<PersonneDTO> createPersonne(PersonneDTO personneDTO) throws Exception {
        log.debug("REST request to create a PersonneDTO object : {} ", personneDTO);
        PersonneDTO aPersonneDTO = personneService.createPersonne(personneDTO);
        return new ResponseEntity<>(aPersonneDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<PersonneDTO> updatePersonne(PersonneDTO personneDTO) throws Exception {
        log.debug("REST request to update the PersonneDTO object : {} ", personneDTO);
        PersonneDTO aPersonneDTO = personneService.updatePersonne(personneDTO);
        return new ResponseEntity<>(aPersonneDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<PersonneDTO>> findAllPersonnes() {
        log.debug("findPersonneDTOAlls() - REST request to get ALL PersonneDTOs ");
        List<PersonneDTO> aPersonneDTOS = personneService.findAllPersonnes();
        return new ResponseEntity<>(aPersonneDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<PersonneDTO> findPersonneById(Long id) {
        log.debug("findPersonneDTOById() - REST request to get PersonneDTO with id: {}", id);
        PersonneDTO aPersonneDTO = personneService.findPersonneById(id);
        return new ResponseEntity<>(aPersonneDTO, HttpStatus.OK);
    }

    @Override
    public void deletePersonne(Long id) {
        log.debug("deletePersonneDTO() - REST request to delete PersonneDTO with id: {}", id);
        personneService.deletePersonne(id);
    }

   /* @Override
    public ResponseEntity<List<PersonneDTO>> findPersonneByNomPrenom(Optional<String> nom, Optional<String> prenom) {
        List<PersonneDTO> dtos = personneService.findPersonneByNomPrenom(nom, prenom);
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }*/

    // Start user code
    @Override
    public ResponseEntity<List<PersonneDTO>> findPersonneByNomPrenom(
            @PathVariable(name = "nom", required = false) String nom,
            @PathVariable(name = "prenom", required = false) String prenom) {
        List<PersonneDTO> dtos = personneService.findPersonneByNomPrenom(nom, prenom);
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<PersonneDTO>> findPersonneByDateNaissance(String dateNaissance) {
        if (dateNaissance == null){
            return null;
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        List<PersonneDTO> dtos = personneService.findPersonneByDateNaissance(dateNaissance);
        /*if (dtos.isEmpty()) {
            log.error("Date de naissance invalide ou n'existe pas");
            return null;
        }*/
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<PersonneDTO>> findPersonneByNom(String nom) {
        if (nom == null){
            return null;
        }
        List<PersonneDTO> dtos = personneService.findPersonneByNom(nom);
        if (dtos == null) {
            log.error("nom invalide ou n'existe pas");
            return null;
        }
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<PersonneDTO>> findPersonneByPrenom(String prenom) {
        if (prenom == null){
            return null;
        }
        List<PersonneDTO> dtos = personneService.findPersonneByPrenom(prenom);
        if (dtos == null) {
            log.error("prenom invalide ou n'existe pas");
            return null;
        }
        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }
    // end user code
}
