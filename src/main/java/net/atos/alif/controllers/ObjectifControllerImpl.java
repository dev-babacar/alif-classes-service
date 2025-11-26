package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.ObjectifController;
import net.atos.alif.dto.ObjectifDTO;
import net.atos.alif.services.ObjectifService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class ObjectifControllerImpl implements ObjectifController {

    private final ObjectifService objectifService;

    @Override
    public ResponseEntity<ObjectifDTO> createObjectif(ObjectifDTO objectifDTO) throws Exception {
        log.debug("REST request to create a ObjectifDTO object : {} ", objectifDTO);
        ObjectifDTO aObjectifDTO = objectifService.createObjectif(objectifDTO);
        return new ResponseEntity<>(aObjectifDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ObjectifDTO> updateObjectif(ObjectifDTO objectifDTO) throws Exception {
        log.debug("REST request to update the ObjectifDTO object : {} ", objectifDTO);
        ObjectifDTO aObjectifDTO = objectifService.updateObjectif(objectifDTO);
        return new ResponseEntity<>(aObjectifDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<ObjectifDTO>> findAllObjectifs() {
        log.debug("findObjectifDTOAlls() - REST request to get ALL ObjectifDTOs ");
        List<ObjectifDTO> aObjectifDTOS = objectifService.findAllObjectifs();
        return new ResponseEntity<>(aObjectifDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ObjectifDTO> findObjectifById(Long id) {
        log.debug("findObjectifDTOById() - REST request to get ObjectifDTO with id: {}", id);
        ObjectifDTO aObjectifDTO = objectifService.findObjectifById(id);
        return new ResponseEntity<>(aObjectifDTO, HttpStatus.OK);
    }

    @Override
    public void deleteObjectif(Long id) {
        log.debug("deleteObjectifDTO() - REST request to delete ObjectifDTO with id: {}", id);
        objectifService.deleteObjectif(id);
    }
}
