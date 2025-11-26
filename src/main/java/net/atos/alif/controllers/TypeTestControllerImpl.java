package net.atos.alif.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.controllers.api.TypeTestController;
import net.atos.alif.dto.TypeTestDTO;
import net.atos.alif.services.TypeTestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@AllArgsConstructor
@RestController
public class TypeTestControllerImpl implements TypeTestController {

    private final TypeTestService typeTestService;

    @Override
    public ResponseEntity<TypeTestDTO> createTypeTest(TypeTestDTO typeTestDTO) throws Exception {
        log.debug("REST request to create a TypeTestDTO object : {} ", typeTestDTO);
        TypeTestDTO aTypeTestDTO = typeTestService.createTypeTest(typeTestDTO);
        return new ResponseEntity<>(aTypeTestDTO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<TypeTestDTO> updateTypeTest(TypeTestDTO typeTestDTO) throws Exception {
        log.debug("REST request to update the TypeTestDTO object : {} ", typeTestDTO);
        TypeTestDTO aTypeTestDTO = typeTestService.updateTypeTest(typeTestDTO);
        return new ResponseEntity<>(aTypeTestDTO, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<TypeTestDTO>> findAllTypeTests() {
        log.debug("findTypeTestDTOAlls() - REST request to get ALL TypeTestDTOs ");
        List<TypeTestDTO> aTypeTestDTOS = typeTestService.findAllTypeTests();
        return new ResponseEntity<>(aTypeTestDTOS, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<TypeTestDTO> findTypeTestById(Long id) {
        log.debug("findTypeTestDTOById() - REST request to get TypeTestDTO with id: {}", id);
        TypeTestDTO aTypeTestDTO = typeTestService.findTypeTestById(id);
        return new ResponseEntity<>(aTypeTestDTO, HttpStatus.OK);
    }

    @Override
    public void deleteTypeTest(Long id) {
        log.debug("deleteTypeTestDTO() - REST request to delete TypeTestDTO with id: {}", id);
        typeTestService.deleteTypeTest(id);
    }
}
