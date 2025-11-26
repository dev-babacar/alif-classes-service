package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.CompetenceController;
import net.atos.alif.dto.CompetenceDTO;
import net.atos.alif.services.CompetenceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class CompetenceControllerImpl implements CompetenceController {

    private final CompetenceService competenceService;

    @Override
    public ResponseEntity<CompetenceDTO> createCompetence(CompetenceDTO competenceDTO) throws Exception {
        log.debug("REST request to create a CompetenceDTO object : {} ", competenceDTO);
        CompetenceDTO aCompetenceDTO = competenceService.createCompetence(competenceDTO);
        return new ResponseEntity<>(aCompetenceDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<CompetenceDTO> updateCompetence(CompetenceDTO competenceDTO) throws Exception {
        log.debug("REST request to update the CompetenceDTO object : {} ", competenceDTO);
        CompetenceDTO aCompetenceDTO = competenceService.updateCompetence(competenceDTO);
        return new ResponseEntity<>(aCompetenceDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<CompetenceDTO>> findAllCompetences() {
        log.debug("findCompetenceDTOAlls() - REST request to get ALL CompetenceDTOs ");
        List<CompetenceDTO> aCompetenceDTOS = competenceService.findAllCompetences();
        return new ResponseEntity<>(aCompetenceDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<CompetenceDTO> findCompetenceById(Long id) {
        log.debug("findCompetenceDTOById() - REST request to get CompetenceDTO with id: {}", id);
        CompetenceDTO aCompetenceDTO = competenceService.findCompetenceById(id);
        return new ResponseEntity<>(aCompetenceDTO, HttpStatus.OK);
    }

    @Override
    public void deleteCompetence(Long id) {
        log.debug("deleteCompetenceDTO() - REST request to delete CompetenceDTO with id: {}", id);
        competenceService.deleteCompetence(id);
    }
}
