package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.NiveauTypeTestController;
import net.atos.alif.dto.NiveauTypeTestDTO;
import net.atos.alif.services.NiveauTypeTestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class NiveauTypeTestControllerImpl implements NiveauTypeTestController {

    private final NiveauTypeTestService niveauTypeTestService;

    @Override
    public ResponseEntity<NiveauTypeTestDTO> createNiveauTypeTest(NiveauTypeTestDTO niveauTypeTestDTO) throws Exception {
        log.debug("REST request to create a NiveauTypeTestDTO object : {} ", niveauTypeTestDTO);
        NiveauTypeTestDTO aNiveauTypeTestDTO = niveauTypeTestService.createNiveauTypeTest(niveauTypeTestDTO);
        return new ResponseEntity<>(aNiveauTypeTestDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<NiveauTypeTestDTO> updateNiveauTypeTest(NiveauTypeTestDTO niveauTypeTestDTO) throws Exception {
        log.debug("REST request to update the NiveauTypeTestDTO object : {} ", niveauTypeTestDTO);
        NiveauTypeTestDTO aNiveauTypeTestDTO = niveauTypeTestService.updateNiveauTypeTest(niveauTypeTestDTO);
        return new ResponseEntity<>(aNiveauTypeTestDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<NiveauTypeTestDTO>> findAllNiveauTypeTests() {
        log.debug("findNiveauTypeTestDTOAlls() - REST request to get ALL NiveauTypeTestDTOs ");
        List<NiveauTypeTestDTO> aNiveauTypeTestDTOS = niveauTypeTestService.findAllNiveauTypeTests();
        return new ResponseEntity<>(aNiveauTypeTestDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<NiveauTypeTestDTO> findNiveauTypeTestById(Long id) {
        log.debug("findNiveauTypeTestDTOById() - REST request to get NiveauTypeTestDTO with id: {}", id);
        NiveauTypeTestDTO aNiveauTypeTestDTO = niveauTypeTestService.findNiveauTypeTestById(id);
        return new ResponseEntity<>(aNiveauTypeTestDTO, HttpStatus.OK);
    }

    @Override
    public void deleteNiveauTypeTest(Long id) {
        log.debug("deleteNiveauTypeTestDTO() - REST request to delete NiveauTypeTestDTO with id: {}", id);
        niveauTypeTestService.deleteNiveauTypeTest(id);
    }
}
