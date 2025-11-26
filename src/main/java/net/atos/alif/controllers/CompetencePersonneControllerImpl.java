package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.CompetencePersonneController;
import net.atos.alif.dto.CompetencePersonneDTO;
import net.atos.alif.services.CompetencePersonneService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class CompetencePersonneControllerImpl implements CompetencePersonneController {

    private final CompetencePersonneService competencePersonneService;

    @Override
    public ResponseEntity<CompetencePersonneDTO> createCompetencePersonne(CompetencePersonneDTO competencePersonneDTO) throws Exception {
        log.debug("REST request to create a CompetencePersonneDTO object : {} ", competencePersonneDTO);
        CompetencePersonneDTO aCompetencePersonneDTO = competencePersonneService.createCompetencePersonne(competencePersonneDTO);
        return new ResponseEntity<>(aCompetencePersonneDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<CompetencePersonneDTO> updateCompetencePersonne(CompetencePersonneDTO competencePersonneDTO) throws Exception {
        log.debug("REST request to update the CompetencePersonneDTO object : {} ", competencePersonneDTO);
        CompetencePersonneDTO aCompetencePersonneDTO = competencePersonneService.updateCompetencePersonne(competencePersonneDTO);
        return new ResponseEntity<>(aCompetencePersonneDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<CompetencePersonneDTO>> findAllCompetencePersonnes() {
        log.debug("findCompetencePersonneDTOAlls() - REST request to get ALL CompetencePersonneDTOs ");
        List<CompetencePersonneDTO> aCompetencePersonneDTOS = competencePersonneService.findAllCompetencePersonnes();
        return new ResponseEntity<>(aCompetencePersonneDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<CompetencePersonneDTO> findCompetencePersonneById(Long id) {
        log.debug("findCompetencePersonneDTOById() - REST request to get CompetencePersonneDTO with id: {}", id);
        CompetencePersonneDTO aCompetencePersonneDTO = competencePersonneService.findCompetencePersonneById(id);
        return new ResponseEntity<>(aCompetencePersonneDTO, HttpStatus.OK);
    }

    @Override
    public void deleteCompetencePersonne(Long id) {
        log.debug("deleteCompetencePersonneDTO() - REST request to delete CompetencePersonneDTO with id: {}", id);
        competencePersonneService.deleteCompetencePersonne(id);
    }
}
