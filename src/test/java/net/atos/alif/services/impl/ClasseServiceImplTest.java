//package net.atos.alif.services.impl;
//
//import net.atos.alif.enums.Mode;
//import net.atos.alif.enums.statut;
//import net.atos.alif.exception.InvalidEntityException;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.math.BigDecimal;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//class ClasseServiceImplTest {
//
//
//    @Autowired
//    private ClasseService classeService;
//
//
//    @Test
//    void shouldSaveClasseWithSuccess() {
//
//        ClasseDTO expected = ClasseDTO.builder()
//                .formateur("FormTest")
//                .mensualite(new BigDecimal("10000"))
//                .test(false)
//                .mode(Mode.ONLINE)
//                .statut(statut.IN_PROGRESS)
//                .build();
//
//        ClasseDTO classeDto = classeService.save(expected);
//
//        assertNotNull(classeDto);
//        assertNotNull(classeDto.getId());
//        assertEquals(expected.getFormateur(), classeDto.getFormateur());
//        assertEquals(expected.getMode(), classeDto.getMode());
//        assertEquals(expected.getStatut(), classeDto.getStatut());
//
//    }
//    @Test
//    void shouldUpdateClasseWithSuccess() {
//        ClasseDTO expected = ClasseDTO.builder()
//                .id(2L)
//                .formateur("FormTest")
//                .mensualite(new BigDecimal("10000"))
//                .test(false)
//                .mode(Mode.ONLINE)
//                .statut(statut.IN_PROGRESS)
//                .build();
//
//        ClasseDTO classeDto = classeService.update(expected);
//
//        assertNotNull(classeDto);
//        assertEquals(expected.getId(), classeDto.getId());
//        assertEquals(expected.getFormateur(), classeDto.getFormateur());
//        assertEquals(expected.getMode(), classeDto.getMode());
//        assertEquals(expected.getStatut(), classeDto.getStatut());
//    }
//
//
//    @Test
//    void shouldUpdateCourseWithException() {
//        ClasseDTO expected = ClasseDTO.builder()
//                .id(null)
//                .formateur("FormTest")
//                .mensualite(new BigDecimal("10000") )
//                .test(false)
//                .mode(Mode.ONLINE)
//                .statut(statut.IN_PROGRESS)
//                .build();
//
//        Throwable exception =  assertThrows(
//                InvalidEntityException.class,
//                ()-> classeService.update(expected)
//        );
//
//        assertEquals("Cette classe n'existe pas", exception.getMessage());
//    }
//
//    @Test
//    void shouldQueryClasseWithException() {
//
//        assertThrows(
//                javax.persistence.EntityNotFoundException.class,
//                () -> classeService.findById(1L)
//        );
//    }
//
//    @Test
//    void ShouldNotDeleteCousrWithException(){
//
//        assertThrows(
//                javax.persistence.EntityNotFoundException.class,
//                ()-> classeService.delete(1L)
//        );
//    }
//    @Test
//    void ShouldDeleteCousrWithsuccess(){
//
//        ClasseDTO initilaClasse = ClasseDTO.builder()
//                .formateur("FormTest")
//                .mensualite(new BigDecimal("10000"))
//                .test(false)
//                .mode(Mode.ONLINE)
//                .statut(statut.IN_PROGRESS)
//                .build();
//
//        ClasseDTO courToDelete = classeService.save(initilaClasse);
//
//        assertDoesNotThrow( ()-> classeService.delete(courToDelete.getId()));
//    }
//
//
//}