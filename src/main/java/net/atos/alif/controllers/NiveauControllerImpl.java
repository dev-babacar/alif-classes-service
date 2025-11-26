package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.NiveauController;
import net.atos.alif.dto.NiveauDTO;
import net.atos.alif.services.NiveauService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class NiveauControllerImpl implements NiveauController {

    private final NiveauService niveauService;

    @Override
    public ResponseEntity<NiveauDTO> createNiveau(NiveauDTO niveauDTO) throws Exception {
        log.debug("REST request to create a NiveauDTO object : {} ", niveauDTO);
        NiveauDTO aNiveauDTO = niveauService.createNiveau(niveauDTO);
        return new ResponseEntity<>(aNiveauDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<NiveauDTO> updateNiveau(NiveauDTO niveauDTO) throws Exception {
        log.debug("REST request to update the NiveauDTO object : {} ", niveauDTO);
        NiveauDTO aNiveauDTO = niveauService.updateNiveau(niveauDTO);
        return new ResponseEntity<>(aNiveauDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<NiveauDTO>> findAllNiveaus() {
        log.debug("findNiveauDTOAlls() - REST request to get ALL NiveauDTOs ");
        List<NiveauDTO> aNiveauDTOS = niveauService.findAllNiveaus();
        return new ResponseEntity<>(aNiveauDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<NiveauDTO> findNiveauById(Long id) {
        log.debug("findNiveauDTOById() - REST request to get NiveauDTO with id: {}", id);
        NiveauDTO aNiveauDTO = niveauService.findNiveauById(id);
        return new ResponseEntity<>(aNiveauDTO, HttpStatus.OK);
    }

    @Override
    public void deleteNiveau(Long id) {
        log.debug("deleteNiveauDTO() - REST request to delete NiveauDTO with id: {}", id);
        niveauService.deleteNiveau(id);
    }
}
