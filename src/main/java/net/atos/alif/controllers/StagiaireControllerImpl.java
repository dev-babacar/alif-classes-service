package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.StagiaireController;
import net.atos.alif.dto.StagiaireDTO;
import net.atos.alif.services.StagiaireService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class StagiaireControllerImpl implements StagiaireController {

    private final StagiaireService stagiaireService;

    @Override
    public ResponseEntity<StagiaireDTO> createStagiaire(StagiaireDTO stagiaireDTO) throws Exception {
        log.debug("REST request to create a StagiaireDTO object : {} ", stagiaireDTO);
        StagiaireDTO aStagiaireDTO = stagiaireService.createStagiaire(stagiaireDTO);
        return new ResponseEntity<>(aStagiaireDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<StagiaireDTO> updateStagiaire(StagiaireDTO stagiaireDTO) throws Exception {
        log.debug("REST request to update the StagiaireDTO object : {} ", stagiaireDTO);
        StagiaireDTO aStagiaireDTO = stagiaireService.updateStagiaire(stagiaireDTO);
        return new ResponseEntity<>(aStagiaireDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<StagiaireDTO>> findAllStagiaires() {
        log.debug("findStagiaireDTOAlls() - REST request to get ALL StagiaireDTOs ");
        List<StagiaireDTO> aStagiaireDTOS = stagiaireService.findAllStagiaires();
        return new ResponseEntity<>(aStagiaireDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<StagiaireDTO> findStagiaireById(Long id) {
        log.debug("findStagiaireDTOById() - REST request to get StagiaireDTO with id: {}", id);
        StagiaireDTO aStagiaireDTO = stagiaireService.findStagiaireById(id);
        return new ResponseEntity<>(aStagiaireDTO, HttpStatus.OK);
    }

    @Override
    public void deleteStagiaire(Long id) {
        log.debug("deleteStagiaireDTO() - REST request to delete StagiaireDTO with id: {}", id);
        stagiaireService.deleteStagiaire(id);
    }
}
