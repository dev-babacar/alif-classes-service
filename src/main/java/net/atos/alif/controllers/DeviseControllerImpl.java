package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.DeviseController;
import net.atos.alif.dto.DeviseDTO;
import net.atos.alif.services.DeviseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class DeviseControllerImpl implements DeviseController {

    private final DeviseService deviseService;

    @Override
    public ResponseEntity<DeviseDTO> createDevise(DeviseDTO deviseDTO) throws Exception {
        log.debug("REST request to create a DeviseDTO object : {} ", deviseDTO);
        DeviseDTO aDeviseDTO = deviseService.createDevise(deviseDTO);
        return new ResponseEntity<>(aDeviseDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<DeviseDTO> updateDevise(DeviseDTO deviseDTO) throws Exception {
        log.debug("REST request to update the DeviseDTO object : {} ", deviseDTO);
        DeviseDTO aDeviseDTO = deviseService.updateDevise(deviseDTO);
        return new ResponseEntity<>(aDeviseDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<DeviseDTO>> findAllDevises() {
        log.debug("findDeviseDTOAlls() - REST request to get ALL DeviseDTOs ");
        List<DeviseDTO> aDeviseDTOS = deviseService.findAllDevises();
        return new ResponseEntity<>(aDeviseDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<DeviseDTO> findDeviseById(Long id) {
        log.debug("findDeviseDTOById() - REST request to get DeviseDTO with id: {}", id);
        DeviseDTO aDeviseDTO = deviseService.findDeviseById(id);
        return new ResponseEntity<>(aDeviseDTO, HttpStatus.OK);
    }

    @Override
    public void deleteDevise(Long id) {
        log.debug("deleteDeviseDTO() - REST request to delete DeviseDTO with id: {}", id);
        deviseService.deleteDevise(id);
    }
}
