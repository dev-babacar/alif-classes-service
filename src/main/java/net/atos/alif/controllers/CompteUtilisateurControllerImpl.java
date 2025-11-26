package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.CompteUtilisateurController;
import net.atos.alif.dto.CompteUtilisateurDTO;
import net.atos.alif.services.CompteUtilisateurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class CompteUtilisateurControllerImpl implements CompteUtilisateurController {

    private final CompteUtilisateurService compteUtilisateurService;

    @Override
    public ResponseEntity<CompteUtilisateurDTO> createCompteUtilisateur(CompteUtilisateurDTO compteUtilisateurDTO) throws Exception {
        log.debug("REST request to create a CompteUtilisateurDTO object : {} ", compteUtilisateurDTO);
        CompteUtilisateurDTO aCompteUtilisateurDTO = compteUtilisateurService.createCompteUtilisateur(compteUtilisateurDTO);
        return new ResponseEntity<>(aCompteUtilisateurDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<CompteUtilisateurDTO> updateCompteUtilisateur(CompteUtilisateurDTO compteUtilisateurDTO) throws Exception {
        log.debug("REST request to update the CompteUtilisateurDTO object : {} ", compteUtilisateurDTO);
        CompteUtilisateurDTO aCompteUtilisateurDTO = compteUtilisateurService.updateCompteUtilisateur(compteUtilisateurDTO);
        return new ResponseEntity<>(aCompteUtilisateurDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<CompteUtilisateurDTO>> findAllCompteUtilisateurs() {
        log.debug("findCompteUtilisateurDTOAlls() - REST request to get ALL CompteUtilisateurDTOs ");
        List<CompteUtilisateurDTO> aCompteUtilisateurDTOS = compteUtilisateurService.findAllCompteUtilisateurs();
        return new ResponseEntity<>(aCompteUtilisateurDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<CompteUtilisateurDTO> findCompteUtilisateurById(Long id) {
        log.debug("findCompteUtilisateurDTOById() - REST request to get CompteUtilisateurDTO with id: {}", id);
        CompteUtilisateurDTO aCompteUtilisateurDTO = compteUtilisateurService.findCompteUtilisateurById(id);
        return new ResponseEntity<>(aCompteUtilisateurDTO, HttpStatus.OK);
    }

    @Override
    public void deleteCompteUtilisateur(Long id) {
        log.debug("deleteCompteUtilisateurDTO() - REST request to delete CompteUtilisateurDTO with id: {}", id);
        compteUtilisateurService.deleteCompteUtilisateur(id);
    }
}
