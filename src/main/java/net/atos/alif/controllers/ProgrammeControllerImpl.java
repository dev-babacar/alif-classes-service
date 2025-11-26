package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.ProgrammeController;
import net.atos.alif.dto.ProgrammeDTO;
import net.atos.alif.services.ProgrammeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class ProgrammeControllerImpl implements ProgrammeController {

    private final ProgrammeService programmeService;

    @Override
    public ResponseEntity<ProgrammeDTO> createProgramme(ProgrammeDTO programmeDTO) throws Exception {
        log.debug("REST request to create a ProgrammeDTO object : {} ", programmeDTO);
        ProgrammeDTO aProgrammeDTO = programmeService.createProgramme(programmeDTO);
        return new ResponseEntity<>(aProgrammeDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ProgrammeDTO> updateProgramme(ProgrammeDTO programmeDTO) throws Exception {
        log.debug("REST request to update the ProgrammeDTO object : {} ", programmeDTO);
        ProgrammeDTO aProgrammeDTO = programmeService.updateProgramme(programmeDTO);
        return new ResponseEntity<>(aProgrammeDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<ProgrammeDTO>> findAllProgrammes() {
        log.debug("findProgrammeDTOAlls() - REST request to get ALL ProgrammeDTOs ");
        List<ProgrammeDTO> aProgrammeDTOS = programmeService.findAllProgrammes();
        return new ResponseEntity<>(aProgrammeDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ProgrammeDTO> findProgrammeById(Long id) {
        log.debug("findProgrammeDTOById() - REST request to get ProgrammeDTO with id: {}", id);
        ProgrammeDTO aProgrammeDTO = programmeService.findProgrammeById(id);
        return new ResponseEntity<>(aProgrammeDTO, HttpStatus.OK);
    }

    @Override
    public void deleteProgramme(Long id) {
        log.debug("deleteProgrammeDTO() - REST request to delete ProgrammeDTO with id: {}", id);
        programmeService.deleteProgramme(id);
    }
}
