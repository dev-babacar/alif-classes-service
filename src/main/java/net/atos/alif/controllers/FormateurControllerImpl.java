package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.FormateurController;
import net.atos.alif.dto.FormateurDTO;
import net.atos.alif.services.FormateurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class FormateurControllerImpl implements FormateurController {

    private final FormateurService formateurService;

    @Override
    public ResponseEntity<FormateurDTO> createFormateur(FormateurDTO formateurDTO) throws Exception {
        log.debug("REST request to create a FormateurDTO object : {} ", formateurDTO);
        FormateurDTO aFormateurDTO = formateurService.createFormateur(formateurDTO);
        return new ResponseEntity<>(aFormateurDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<FormateurDTO> updateFormateur(FormateurDTO formateurDTO) throws Exception {
        log.debug("REST request to update the FormateurDTO object : {} ", formateurDTO);
        FormateurDTO aFormateurDTO = formateurService.updateFormateur(formateurDTO);
        return new ResponseEntity<>(aFormateurDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<FormateurDTO>> findAllFormateurs() {
        log.debug("findFormateurDTOAlls() - REST request to get ALL FormateurDTOs ");
        List<FormateurDTO> aFormateurDTOS = formateurService.findAllFormateurs();
        return new ResponseEntity<>(aFormateurDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<FormateurDTO> findFormateurById(Long id) {
        log.debug("findFormateurDTOById() - REST request to get FormateurDTO with id: {}", id);
        FormateurDTO aFormateurDTO = formateurService.findFormateurById(id);
        return new ResponseEntity<>(aFormateurDTO, HttpStatus.OK);
    }

    @Override
    public void deleteFormateur(Long id) {
        log.debug("deleteFormateurDTO() - REST request to delete FormateurDTO with id: {}", id);
        formateurService.deleteFormateur(id);
    }
}
