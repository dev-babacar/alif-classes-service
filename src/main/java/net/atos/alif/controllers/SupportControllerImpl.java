package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.SupportController;
import net.atos.alif.dto.SupportDTO;
import net.atos.alif.services.SupportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class SupportControllerImpl implements SupportController {

    private final SupportService supportService;

    @Override
    public ResponseEntity<SupportDTO> createSupport(SupportDTO supportDTO) throws Exception {
        log.debug("REST request to create a SupportDTO object : {} ", supportDTO);
        SupportDTO aSupportDTO = supportService.createSupport(supportDTO);
        return new ResponseEntity<>(aSupportDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<SupportDTO> updateSupport(SupportDTO supportDTO) throws Exception {
        log.debug("REST request to update the SupportDTO object : {} ", supportDTO);
        SupportDTO aSupportDTO = supportService.updateSupport(supportDTO);
        return new ResponseEntity<>(aSupportDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<SupportDTO>> findAllSupports() {
        log.debug("findSupportDTOAlls() - REST request to get ALL SupportDTOs ");
        List<SupportDTO> aSupportDTOS = supportService.findAllSupports();
        return new ResponseEntity<>(aSupportDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<SupportDTO> findSupportById(Long id) {
        log.debug("findSupportDTOById() - REST request to get SupportDTO with id: {}", id);
        SupportDTO aSupportDTO = supportService.findSupportById(id);
        return new ResponseEntity<>(aSupportDTO, HttpStatus.OK);
    }

    @Override
    public void deleteSupport(Long id) {
        log.debug("deleteSupportDTO() - REST request to delete SupportDTO with id: {}", id);
        supportService.deleteSupport(id);
    }
}
