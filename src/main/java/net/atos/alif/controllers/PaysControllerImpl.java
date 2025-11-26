package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.PaysController;
import net.atos.alif.dto.PaysDTO;
import net.atos.alif.services.PaysService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class PaysControllerImpl implements PaysController {

    private final PaysService paysService;

    @Override
    public ResponseEntity<PaysDTO> createPays(PaysDTO paysDTO) throws Exception {
        log.debug("REST request to create a PaysDTO object : {} ", paysDTO);
        PaysDTO aPaysDTO = paysService.createPays(paysDTO);
        return new ResponseEntity<>(aPaysDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<PaysDTO> updatePays(PaysDTO paysDTO) throws Exception {
        log.debug("REST request to update the PaysDTO object : {} ", paysDTO);
        PaysDTO aPaysDTO = paysService.updatePays(paysDTO);
        return new ResponseEntity<>(aPaysDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<PaysDTO>> findAllPayss() {
        log.debug("findPaysDTOAlls() - REST request to get ALL PaysDTOs ");
        List<PaysDTO> aPaysDTOS = paysService.findAllPayss();
        return new ResponseEntity<>(aPaysDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<PaysDTO> findPaysById(Long id) {
        log.debug("findPaysDTOById() - REST request to get PaysDTO with id: {}", id);
        PaysDTO aPaysDTO = paysService.findPaysById(id);
        return new ResponseEntity<>(aPaysDTO, HttpStatus.OK);
    }

    @Override
    public void deletePays(Long id) {
        log.debug("deletePaysDTO() - REST request to delete PaysDTO with id: {}", id);
        paysService.deletePays(id);
    }
}
