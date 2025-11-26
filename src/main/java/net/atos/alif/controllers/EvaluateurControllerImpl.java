package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.EvaluateurController;
import net.atos.alif.dto.EvaluateurDTO;
import net.atos.alif.services.EvaluateurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class EvaluateurControllerImpl implements EvaluateurController {

    private final EvaluateurService evaluateurService;

    @Override
    public ResponseEntity<EvaluateurDTO> createEvaluateur(EvaluateurDTO evaluateurDTO) throws Exception {
        log.debug("REST request to create a EvaluateurDTO object : {} ", evaluateurDTO);
        EvaluateurDTO aEvaluateurDTO = evaluateurService.createEvaluateur(evaluateurDTO);
        return new ResponseEntity<>(aEvaluateurDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<EvaluateurDTO> updateEvaluateur(EvaluateurDTO evaluateurDTO) throws Exception {
        log.debug("REST request to update the EvaluateurDTO object : {} ", evaluateurDTO);
        EvaluateurDTO aEvaluateurDTO = evaluateurService.updateEvaluateur(evaluateurDTO);
        return new ResponseEntity<>(aEvaluateurDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<EvaluateurDTO>> findAllEvaluateurs() {
        log.debug("findEvaluateurDTOAlls() - REST request to get ALL EvaluateurDTOs ");
        List<EvaluateurDTO> aEvaluateurDTOS = evaluateurService.findAllEvaluateurs();
        return new ResponseEntity<>(aEvaluateurDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<EvaluateurDTO> findEvaluateurById(Long id) {
        log.debug("findEvaluateurDTOById() - REST request to get EvaluateurDTO with id: {}", id);
        EvaluateurDTO aEvaluateurDTO = evaluateurService.findEvaluateurById(id);
        return new ResponseEntity<>(aEvaluateurDTO, HttpStatus.OK);
    }

    @Override
    public void deleteEvaluateur(Long id) {
        log.debug("deleteEvaluateurDTO() - REST request to delete EvaluateurDTO with id: {}", id);
        evaluateurService.deleteEvaluateur(id);
    }
}
