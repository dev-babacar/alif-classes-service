package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.MensualiteController;
import net.atos.alif.dto.MensualiteDTO;
import net.atos.alif.services.MensualiteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class MensualiteControllerImpl implements MensualiteController {

    private final MensualiteService mensualiteService;

    @Override
    public ResponseEntity<MensualiteDTO> createMensualite(MensualiteDTO mensualiteDTO) throws Exception {
        log.debug("REST request to create a MensualiteDTO object : {} ", mensualiteDTO);
        MensualiteDTO aMensualiteDTO = mensualiteService.createMensualite(mensualiteDTO);
        return new ResponseEntity<>(aMensualiteDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MensualiteDTO> updateMensualite(MensualiteDTO mensualiteDTO) throws Exception {
        log.debug("REST request to update the MensualiteDTO object : {} ", mensualiteDTO);
        MensualiteDTO aMensualiteDTO = mensualiteService.updateMensualite(mensualiteDTO);
        return new ResponseEntity<>(aMensualiteDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<MensualiteDTO>> findAllMensualites() {
        log.debug("findMensualiteDTOAlls() - REST request to get ALL MensualiteDTOs ");
        List<MensualiteDTO> aMensualiteDTOS = mensualiteService.findAllMensualites();
        return new ResponseEntity<>(aMensualiteDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MensualiteDTO> findMensualiteById(Long id) {
        log.debug("findMensualiteDTOById() - REST request to get MensualiteDTO with id: {}", id);
        MensualiteDTO aMensualiteDTO = mensualiteService.findMensualiteById(id);
        return new ResponseEntity<>(aMensualiteDTO, HttpStatus.OK);
    }

    @Override
    public void deleteMensualite(Long id) {
        log.debug("deleteMensualiteDTO() - REST request to delete MensualiteDTO with id: {}", id);
        mensualiteService.deleteMensualite(id);
    }
}
