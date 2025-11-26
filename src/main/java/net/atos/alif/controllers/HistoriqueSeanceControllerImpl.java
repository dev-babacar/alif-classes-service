package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.HistoriqueSeanceController;
import net.atos.alif.dto.HistoriqueSeanceDTO;
import net.atos.alif.services.HistoriqueSeanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class HistoriqueSeanceControllerImpl implements HistoriqueSeanceController {

    private final HistoriqueSeanceService historiqueSeanceService;

    @Override
    public ResponseEntity<HistoriqueSeanceDTO> createHistoriqueSeance(HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception {
        log.debug("REST request to create a HistoriqueSeanceDTO object : {} ", historiqueSeanceDTO);
        HistoriqueSeanceDTO aHistoriqueSeanceDTO = historiqueSeanceService.createHistoriqueSeance(historiqueSeanceDTO);
        return new ResponseEntity<>(aHistoriqueSeanceDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<HistoriqueSeanceDTO> updateHistoriqueSeance(HistoriqueSeanceDTO historiqueSeanceDTO) throws Exception {
        log.debug("REST request to update the HistoriqueSeanceDTO object : {} ", historiqueSeanceDTO);
        HistoriqueSeanceDTO aHistoriqueSeanceDTO = historiqueSeanceService.updateHistoriqueSeance(historiqueSeanceDTO);
        return new ResponseEntity<>(aHistoriqueSeanceDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<HistoriqueSeanceDTO>> findAllHistoriqueSeances() {
        log.debug("findHistoriqueSeanceDTOAlls() - REST request to get ALL HistoriqueSeanceDTOs ");
        List<HistoriqueSeanceDTO> aHistoriqueSeanceDTOS = historiqueSeanceService.findAllHistoriqueSeances();
        return new ResponseEntity<>(aHistoriqueSeanceDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<HistoriqueSeanceDTO> findHistoriqueSeanceById(Long id) {
        log.debug("findHistoriqueSeanceDTOById() - REST request to get HistoriqueSeanceDTO with id: {}", id);
        HistoriqueSeanceDTO aHistoriqueSeanceDTO = historiqueSeanceService.findHistoriqueSeanceById(id);
        return new ResponseEntity<>(aHistoriqueSeanceDTO, HttpStatus.OK);
    }

    @Override
    public void deleteHistoriqueSeance(Long id) {
        log.debug("deleteHistoriqueSeanceDTO() - REST request to delete HistoriqueSeanceDTO with id: {}", id);
        historiqueSeanceService.deleteHistoriqueSeance(id);
    }
}
