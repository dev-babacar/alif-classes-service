package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.SeanceController;
import net.atos.alif.dto.SeanceDTO;
import net.atos.alif.services.SeanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class SeanceControllerImpl implements SeanceController {

    private final SeanceService seanceService;

    @Override
    public ResponseEntity<SeanceDTO> createSeance(SeanceDTO seanceDTO) throws Exception {
        log.debug("REST request to create a SeanceDTO object : {} ", seanceDTO);
        SeanceDTO aSeanceDTO = seanceService.createSeance(seanceDTO);
        return new ResponseEntity<>(aSeanceDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<SeanceDTO> updateSeance(SeanceDTO seanceDTO) throws Exception {
        log.debug("REST request to update the SeanceDTO object : {} ", seanceDTO);
        SeanceDTO aSeanceDTO = seanceService.updateSeance(seanceDTO);
        return new ResponseEntity<>(aSeanceDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<SeanceDTO>> findAllSeances() {
        log.debug("findSeanceDTOAlls() - REST request to get ALL SeanceDTOs ");
        List<SeanceDTO> aSeanceDTOS = seanceService.findAllSeances();
        return new ResponseEntity<>(aSeanceDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<SeanceDTO> findSeanceById(Long id) {
        log.debug("findSeanceDTOById() - REST request to get SeanceDTO with id: {}", id);
        SeanceDTO aSeanceDTO = seanceService.findSeanceById(id);
        return new ResponseEntity<>(aSeanceDTO, HttpStatus.OK);
    }

    @Override
    public void deleteSeance(Long id) {
        log.debug("deleteSeanceDTO() - REST request to delete SeanceDTO with id: {}", id);
        seanceService.deleteSeance(id);
    }
}
