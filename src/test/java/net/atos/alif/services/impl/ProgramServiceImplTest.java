/*
package net.atos.alif.services.impl;

import net.atos.alif.dto.ProgramDTO;
import net.atos.alif.exception.InvalidEntityException;
import net.atos.alif.services.ProgramService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProgramServiceImplTest {
    @Autowired
    private ProgramService programService;
    @Test
    void shouldSaveProgramWithSuccess() {

        ProgramDTO expected = ProgramDTO.builder()
                .description("description Programme")
                .fraisInscription(new BigDecimal("156"))
                .presRequis("prerequis")
                .build();

        ProgramDTO programDTO = programService.save(expected);

        assertNotNull(programDTO);
        assertNotNull(programDTO.getId());
        assertEquals(expected.getDescription(), programDTO.getDescription());
        assertEquals(expected.getFraisInscription(),programDTO.getFraisInscription() );

    }
    @Test
    void shouldUpdateProgramWithSuccess() {

        ProgramDTO expected = ProgramDTO.builder()
                .id(4L)
                .description("description Programme")
                .fraisInscription( new BigDecimal("156") )
                .presRequis("prerequis")
                .build();

        ProgramDTO programDTO = programService.save(expected);

        assertNotNull(programDTO);
        assertNotNull(programDTO.getId());
        assertEquals(expected.getDescription(), programDTO.getDescription());
        assertEquals(expected.getFraisInscription(),programDTO.getFraisInscription() );
    }


    @Test
    void shouldUpdateProgramWithException() {

        ProgramDTO expected = ProgramDTO.builder()
                .id(null)
                .description("description Programme")
                .fraisInscription(new BigDecimal("156"))
                .presRequis("prerequis")
                .build();

        Throwable exception =  assertThrows(
                InvalidEntityException.class,
                ()-> programService.update(expected)
        );

        assertEquals("Cette programme n'existe pas", exception.getMessage());
    }

    @Test
    void shouldQueryProgramWithException() {

        assertThrows(
                javax.persistence.EntityNotFoundException.class,
                () -> programService.findById(1L)
        );
    }

    @Test
    void ShouldNotDeleteProgramWithException(){

        assertThrows(
                javax.persistence.EntityNotFoundException.class,
                ()-> programService.delete(1L)
        );
    }
    @Test
    void ShouldDeleteProgramWithsuccess(){


        ProgramDTO initilaProgramme = ProgramDTO.builder()
                .id(null)
                .description("description Programme")
                .fraisInscription(new BigDecimal("156"))
                .presRequis("prerequis")
                .build();

        ProgramDTO programToDelete = programService.save(initilaProgramme);

        assertDoesNotThrow( ()-> programService.delete(programToDelete.getId()));
    }


}*/
