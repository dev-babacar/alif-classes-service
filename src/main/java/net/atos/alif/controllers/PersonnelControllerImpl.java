package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.PersonnelController;
import net.atos.alif.dto.PersonnelDTO;
import net.atos.alif.services.PersonnelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class PersonnelControllerImpl implements PersonnelController {

    private final PersonnelService personnelService;

    @Override
    public ResponseEntity<PersonnelDTO> createPersonnel(PersonnelDTO personnelDTO) throws Exception {
        log.debug("REST request to create a PersonnelDTO object : {} ", personnelDTO);
        PersonnelDTO aPersonnelDTO = personnelService.createPersonnel(personnelDTO);
        return new ResponseEntity<>(aPersonnelDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<PersonnelDTO> updatePersonnel(PersonnelDTO personnelDTO) throws Exception {
        log.debug("REST request to update the PersonnelDTO object : {} ", personnelDTO);
        PersonnelDTO aPersonnelDTO = personnelService.updatePersonnel(personnelDTO);
        return new ResponseEntity<>(aPersonnelDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<PersonnelDTO>> findAllPersonnels() {
        log.debug("findPersonnelDTOAlls() - REST request to get ALL PersonnelDTOs ");
        List<PersonnelDTO> aPersonnelDTOS = personnelService.findAllPersonnels();
        return new ResponseEntity<>(aPersonnelDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<PersonnelDTO> findPersonnelById(Long id) {
        log.debug("findPersonnelDTOById() - REST request to get PersonnelDTO with id: {}", id);
        PersonnelDTO aPersonnelDTO = personnelService.findPersonnelById(id);
        return new ResponseEntity<>(aPersonnelDTO, HttpStatus.OK);
    }

    @Override
    public void deletePersonnel(Long id) {
        log.debug("deletePersonnelDTO() - REST request to delete PersonnelDTO with id: {}", id);
        personnelService.deletePersonnel(id);
    }
}
