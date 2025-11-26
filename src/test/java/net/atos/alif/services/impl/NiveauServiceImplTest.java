//package net.atos.alif.services.impl;
//
//import net.atos.alif.exception.EntityNotFoundException;
//import net.atos.alif.exception.InvalidEntityException;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class NiveauServiceImplTest {
//    @Autowired
//    private NiveauService niveauService;
//    @Test
//    void shouldSaveNiveauWithSuccess() {
//
//        NiveauDTO expedted = NiveauDTO.builder()
//                .code("code")
//                .mensualite(100)
//                .fraisInscription(156)
//                .presRequis("prerequis")
//                .build();
//
//        NiveauDTO niveauDTO = niveauService.save(expedted);
//        assertNotNull(niveauDTO);
//        assertNotNull(niveauDTO.getId());
//        assertEquals(expedted.getCode(), niveauDTO.getCode());
//        assertEquals(expedted.getMensualite(),niveauDTO.getMensualite());
//        assertEquals(expedted.getFraisInscription(), niveauDTO.getFraisInscription());
//        assertEquals(expedted.getPresRequis(), niveauDTO.getPresRequis());
//    }
//
//    @Test
//    void shouldUpdateNiveauWithSuccess() {
//        NiveauDTO expedted = NiveauDTO.builder()
//                .code("code")
//                .mensualite(100)
//                .fraisInscription(156)
//                .presRequis("prerequis")
//                .build();
//
//        NiveauDTO niveauDTO = niveauService.save(expedted);
//        assertNotNull(niveauDTO);
//        assertNotNull(niveauDTO.getId());
//        assertEquals(expedted.getCode(), niveauDTO.getCode());
//        assertEquals(expedted.getMensualite(),niveauDTO.getMensualite());
//        assertEquals(expedted.getFraisInscription(), niveauDTO.getFraisInscription());
//        assertEquals(expedted.getPresRequis(), niveauDTO.getPresRequis());
//    }
//
//
//    @Test
//    void shouldUpdateNiveauWithException() {
//        NiveauDTO expedted = NiveauDTO.builder()
//                .code("code")
//                .mensualite(100)
//                .fraisInscription(156)
//                .presRequis("prerequis")
//                .build();
//
//        Throwable exception =  assertThrows(
//                InvalidEntityException.class,
//                ()-> niveauService.update(expedted)
//        );
//
//        assertEquals("id founis est null", exception.getMessage());
//    }
//
//
//    @Test
//    void shouldQueryNiveauWithSucces() {
//
//        NiveauDTO expected = niveauService.findById(2L);
//
//        assertNotNull(expected);
//        assertNotNull(expected.getId());
//
//    }
//
//    @Test
//    void shouldQueryNiveauWithException() {
//
//        Throwable expected = assertThrows(
//                EntityNotFoundException.class,
//                () -> niveauService.findById(2L)
//        );
//
//        assertEquals("Pas de cour avec ID = 1 trouvé dans la base de donnée", expected.getMessage());
//    }
//
//    @Test
//    void ShouldNotDeleteNiveauWithException(){
//
//        assertThrows(
//                EntityNotFoundException.class,
//                ()-> niveauService.delete(2L)
//        );
//    }
//    @Test
//    void ShouldDeleteNiveauWithsuccess(){
//
//        NiveauDTO initilaNiveau = NiveauDTO.builder()
//                .code("code")
//                .mensualite(100)
//                .fraisInscription(156)
//                .presRequis("prerequis")
//                .build();
//
//        NiveauDTO niveauToDelete = niveauService.save(initilaNiveau);
//
//        assertDoesNotThrow( ()-> niveauService.delete(niveauToDelete.getId()));
//    }
//
//
//}