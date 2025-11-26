package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.ClasseController;
import net.atos.alif.dto.ClasseDTO;
import net.atos.alif.services.ClasseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class ClasseControllerImpl implements ClasseController {

    private final ClasseService classeService;

    @Override
    public ResponseEntity<ClasseDTO> createClasse(ClasseDTO classeDTO) throws Exception {
        log.debug("REST request to create a ClasseDTO object : {} ", classeDTO);
        ClasseDTO aClasseDTO = classeService.createClasse(classeDTO);
        return new ResponseEntity<>(aClasseDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ClasseDTO> updateClasse(ClasseDTO classeDTO) throws Exception {
        log.debug("REST request to update the ClasseDTO object : {} ", classeDTO);
        ClasseDTO aClasseDTO = classeService.updateClasse(classeDTO);
        return new ResponseEntity<>(aClasseDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<ClasseDTO>> findAllClasses() {
        log.debug("findClasseDTOAlls() - REST request to get ALL ClasseDTOs ");
        List<ClasseDTO> aClasseDTOS = classeService.findAllClasses();
        return new ResponseEntity<>(aClasseDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ClasseDTO> findClasseById(Long id) {
        log.debug("findClasseDTOById() - REST request to get ClasseDTO with id: {}", id);
        ClasseDTO aClasseDTO = classeService.findClasseById(id);
        return new ResponseEntity<>(aClasseDTO, HttpStatus.OK);
    }

    @Override
    public void deleteClasse(Long id) {
        log.debug("deleteClasseDTO() - REST request to delete ClasseDTO with id: {}", id);
        classeService.deleteClasse(id);
    }
}
